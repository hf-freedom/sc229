package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class StatisticsService {
    @Autowired
    private DataStorage dataStorage;

    public Statistics getStatistics() {
        Statistics stats = new Statistics();

        List<ProductionOrder> orders = new ArrayList<>(dataStorage.orders.values());
        List<Device> devices = new ArrayList<>(dataStorage.devices.values());

        stats.setTotalOrderCount(orders.size());
        stats.setCompletedOrderCount((int) orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.COMPLETED).count());

        if (orders.size() > 0) {
            stats.setOrderCompletionRate((double) stats.getCompletedOrderCount() / orders.size() * 100);
        } else {
            stats.setOrderCompletionRate(0.0);
        }

        stats.setTotalDeviceCount(devices.size());
        stats.setRunningDeviceCount((int) devices.stream()
                .filter(d -> d.getStatus() == DeviceStatus.RUNNING).count());

        if (devices.size() > 0) {
            stats.setDeviceUtilizationRate((double) stats.getRunningDeviceCount() / devices.size() * 100);
        } else {
            stats.setDeviceUtilizationRate(0.0);
        }

        stats.setAbnormalStopCount(devices.stream()
                .mapToInt(Device::getAbnormalStopCount).sum());

        stats.setDelayedOrderCount((int) orders.stream()
                .filter(o -> o.getStatus() == OrderStatus.DELAYED ||
                        (o.getStatus() != OrderStatus.COMPLETED &&
                                o.getDeliveryDate() != null &&
                                o.getDeliveryDate().isBefore(LocalDateTime.now()))).count());

        return stats;
    }
}
