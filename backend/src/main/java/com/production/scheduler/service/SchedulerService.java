package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SchedulerService {
    @Autowired
    private DataStorage dataStorage;
    @Autowired
    private OrderService orderService;
    @Autowired
    private DeviceService deviceService;
    @Autowired
    private ProcessService processService;

    public ProductionOrder scheduleOrder(String orderId) {
        ProductionOrder order = dataStorage.orders.get(orderId);
        if (order == null) {
            return null;
        }

        if (!orderService.checkMaterialAvailability(orderId)) {
            order.setStatus(OrderStatus.WAITING_MATERIAL);
            return order;
        }

        orderService.reserveMaterials(orderId);

        List<ProductionProcess> processes = createProcessesForOrder(order);
        order.setProcesses(processes);
        order.setStatus(OrderStatus.SCHEDULED);
        order.setScheduledAt(LocalDateTime.now());

        assignProcessesToDevices(order);

        return order;
    }

    private List<ProductionProcess> createProcessesForOrder(ProductionOrder order) {
        List<ProductionProcess> processes = new ArrayList<>();
        String[] processNames = {"切割", "冲压", "焊接", "组装", "检验"};

        for (int i = 0; i < processNames.length; i++) {
            ProductionProcess process = new ProductionProcess();
            process.setId(UUID.randomUUID().toString());
            process.setName(processNames[i]);
            process.setSequence(i + 1);
            process.setOrderId(order.getId());
            process.setQuantity(order.getQuantity());
            process.setCompletedQuantity(0);
            process.setStatus(ProcessStatus.PENDING);
            process.setEstimatedHours(2);

            if (i > 0) {
                process.getPreviousProcessIds().add(processes.get(i - 1).getId());
            }

            dataStorage.processes.put(process.getId(), process);
            processes.add(process);
        }

        return processes;
    }

    private void assignProcessesToDevices(ProductionOrder order) {
        List<Device> availableDevices = deviceService.getAvailableDevices();
        if (availableDevices.isEmpty()) {
            return;
        }

        for (ProductionProcess process : order.getProcesses()) {
            if (process.getStatus() == ProcessStatus.PENDING && canStartProcess(process)) {
                Device device = findSuitableDevice(availableDevices, process);
                if (device != null) {
                    process.setDeviceId(device.getId());
                    deviceService.assignProcessToDevice(device.getId(), order.getId(), process.getId());
                    process.setStatus(ProcessStatus.IN_PROGRESS);
                    process.setStartedAt(LocalDateTime.now());

                    if (order.getStatus() == OrderStatus.SCHEDULED) {
                        order.setStatus(OrderStatus.IN_PRODUCTION);
                    }
                    break;
                }
            }
        }
    }

    private Device findSuitableDevice(List<Device> devices, ProductionProcess process) {
        for (Device device : devices) {
            if (device.getStatus() == DeviceStatus.IDLE) {
                return device;
            }
        }
        return null;
    }

    public boolean canStartProcess(String processId) {
        ProductionProcess process = (ProductionProcess) dataStorage.processes.get(processId);
        if (process == null) {
            return false;
        }
        return canStartProcess(process);
    }

    private boolean canStartProcess(ProductionProcess process) {
        for (String prevId : process.getPreviousProcessIds()) {
            ProductionProcess prev = (ProductionProcess) dataStorage.processes.get(prevId);
            if (prev == null || prev.getStatus() != ProcessStatus.COMPLETED) {
                return false;
            }
        }
        return true;
    }

    public void updateProcessProgress(String processId, Integer completedQuantity) {
        ProductionProcess process = (ProductionProcess) dataStorage.processes.get(processId);
        if (process == null) {
            return;
        }

        if (process.getStatus() == ProcessStatus.PENDING && !canStartProcess(process)) {
            throw new IllegalStateException("前置工序未完成，无法更新进度");
        }

        process.setCompletedQuantity(completedQuantity);

        ProductionOrder order = dataStorage.orders.get(process.getOrderId());
        if (order != null) {
            int totalCompleted = order.getProcesses().stream()
                    .mapToInt(p -> p.getCompletedQuantity())
                    .sum();
            int avgCompleted = totalCompleted / order.getProcesses().size();
            order.setCompletedQuantity(Math.min(avgCompleted, order.getQuantity()));

            if (process.getCompletedQuantity() >= process.getQuantity()) {
                completeProcess(process);
            }
        }
    }

    private void completeProcess(ProductionProcess process) {
        process.setStatus(ProcessStatus.COMPLETED);
        process.setCompletedAt(LocalDateTime.now());

        if (process.getDeviceId() != null) {
            deviceService.releaseDevice(process.getDeviceId());
        }

        ProductionOrder order = dataStorage.orders.get(process.getOrderId());
        if (order != null) {
            boolean allCompleted = order.getProcesses().stream()
                    .allMatch(p -> p.getStatus() == ProcessStatus.COMPLETED);

            if (allCompleted) {
                order.setStatus(OrderStatus.COMPLETED);
                order.setCompletedAt(LocalDateTime.now());
                orderService.consumeMaterials(order.getId());
            } else {
                assignProcessesToDevices(order);
            }
        }
    }

    public List<ProductionOrder> autoSchedule() {
        List<ProductionOrder> pendingOrders = dataStorage.orders.values().stream()
                .filter(o -> o.getStatus() == OrderStatus.PENDING || o.getStatus() == OrderStatus.WAITING_MATERIAL)
                .sorted(Comparator.comparingInt(ProductionOrder::getPriority).reversed())
                .collect(Collectors.toList());

        List<ProductionOrder> scheduled = new ArrayList<>();
        for (ProductionOrder order : pendingOrders) {
            ProductionOrder result = scheduleOrder(order.getId());
            if (result != null && result.getStatus() == OrderStatus.SCHEDULED) {
                scheduled.add(result);
            }
        }
        return scheduled;
    }
}
