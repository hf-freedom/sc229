package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class DeliveryAlertService {
    @Autowired
    private DataStorage dataStorage;

    public List<DeliveryAlert> checkDeliveryAlerts() {
        List<DeliveryAlert> newAlerts = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();

        for (ProductionOrder order : dataStorage.orders.values()) {
            if (order.getStatus() == OrderStatus.COMPLETED || order.getDeliveryDate() == null) {
                continue;
            }

            long remainingDays = ChronoUnit.DAYS.between(now.toLocalDate(), order.getDeliveryDate().toLocalDate());

            if (remainingDays <= 3 && remainingDays >= 0) {
                boolean exists = dataStorage.deliveryAlerts.values().stream()
                        .anyMatch(a -> order.getId().equals(a.getOrderId()) && !a.getHandled());

                if (!exists) {
                    DeliveryAlert alert = new DeliveryAlert();
                    alert.setId(UUID.randomUUID().toString());
                    alert.setOrderId(order.getId());
                    alert.setProductName(order.getProductName());
                    alert.setDeliveryDate(order.getDeliveryDate());
                    alert.setRemainingDays((int) remainingDays);
                    alert.setProgress(order.getProgress());
                    alert.setCreatedAt(now);
                    alert.setHandled(false);

                    dataStorage.deliveryAlerts.put(alert.getId(), alert);
                    newAlerts.add(alert);

                    if (remainingDays <= 0 && order.getProgress() < 100) {
                        order.setStatus(OrderStatus.DELAYED);
                    }
                }
            }
        }

        return newAlerts;
    }

    public List<DeliveryAlert> getAllAlerts() {
        return new ArrayList<>(dataStorage.deliveryAlerts.values());
    }

    public DeliveryAlert handleAlert(String alertId) {
        DeliveryAlert alert = dataStorage.deliveryAlerts.get(alertId);
        if (alert != null) {
            alert.setHandled(true);
        }
        return alert;
    }
}
