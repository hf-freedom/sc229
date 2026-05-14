package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ReplenishmentService {
    @Autowired
    private DataStorage dataStorage;

    public ReplenishmentTask createReplenishmentTask(String orderId, String reason) {
        ProductionOrder order = dataStorage.orders.get(orderId);
        if (order == null) {
            return null;
        }

        int remainingQuantity = order.getQuantity() - order.getCompletedQuantity();
        if (remainingQuantity <= 0) {
            return null;
        }

        ReplenishmentTask task = new ReplenishmentTask();
        task.setId(UUID.randomUUID().toString());
        task.setOrderId(orderId);
        task.setProductName(order.getProductName());
        task.setQuantity(remainingQuantity);
        task.setReason(reason);
        task.setCreatedAt(LocalDateTime.now());
        task.setCompleted(false);

        dataStorage.replenishmentTasks.put(task.getId(), task);
        return task;
    }

    public List<ReplenishmentTask> getAllTasks() {
        return new ArrayList<>(dataStorage.replenishmentTasks.values());
    }

    public ReplenishmentTask completeTask(String taskId) {
        ReplenishmentTask task = dataStorage.replenishmentTasks.get(taskId);
        if (task != null) {
            task.setCompleted(true);
        }
        return task;
    }
}
