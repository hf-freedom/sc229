package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class DeviceService {
    @Autowired
    private DataStorage dataStorage;

    public Device createDevice(Device device) {
        device.setId(UUID.randomUUID().toString());
        device.setStatus(DeviceStatus.IDLE);
        device.setStatusUpdatedAt(LocalDateTime.now());
        device.setTotalRunningHours(0);
        device.setAbnormalStopCount(0);
        dataStorage.devices.put(device.getId(), device);
        return device;
    }

    public List<Device> getAllDevices() {
        return new ArrayList<>(dataStorage.devices.values());
    }

    public Device getDeviceById(String id) {
        return dataStorage.devices.get(id);
    }

    public Device updateDeviceStatus(String deviceId, DeviceStatus status, String reason) {
        Device device = dataStorage.devices.get(deviceId);
        if (device != null) {
            DeviceStatus oldStatus = device.getStatus();
            device.setStatus(status);
            device.setStatusUpdatedAt(LocalDateTime.now());

            if (status == DeviceStatus.STOPPED && oldStatus == DeviceStatus.RUNNING) {
                device.setAbnormalStopCount(device.getAbnormalStopCount() + 1);
                handleAbnormalStop(device);
            }
        }
        return device;
    }

    private void handleAbnormalStop(Device device) {
        String orderId = device.getCurrentOrderId();
        if (orderId != null) {
            ProductionOrder order = dataStorage.orders.get(orderId);
            if (order != null) {
                order.setStatus(OrderStatus.RISK);
            }
        }
    }

    public List<Device> getAvailableDevices() {
        List<Device> available = new ArrayList<>();
        for (Device device : dataStorage.devices.values()) {
            if (device.getStatus() == DeviceStatus.IDLE) {
                available.add(device);
            }
        }
        return available;
    }

    public void assignProcessToDevice(String deviceId, String orderId, String processId) {
        Device device = dataStorage.devices.get(deviceId);
        if (device != null) {
            device.setCurrentOrderId(orderId);
            device.setCurrentProcessId(processId);
            device.setStatus(DeviceStatus.RUNNING);
            device.setStatusUpdatedAt(LocalDateTime.now());
        }
    }

    public void releaseDevice(String deviceId) {
        Device device = dataStorage.devices.get(deviceId);
        if (device != null) {
            device.setCurrentOrderId(null);
            device.setCurrentProcessId(null);
            device.setStatus(DeviceStatus.IDLE);
            device.setStatusUpdatedAt(LocalDateTime.now());
        }
    }
}
