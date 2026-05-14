package com.production.scheduler.service;

import com.production.scheduler.model.*;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class DataStorage {
    public final Map<String, ProductionOrder> orders = new ConcurrentHashMap<>();
    public final Map<String, Material> materials = new ConcurrentHashMap<>();
    public final Map<String, Device> devices = new ConcurrentHashMap<>();
    public final Map<String, Object> processes = new ConcurrentHashMap<>();
    public final Map<String, ReplenishmentTask> replenishmentTasks = new ConcurrentHashMap<>();
    public final Map<String, DeliveryAlert> deliveryAlerts = new ConcurrentHashMap<>();
    public final Map<String, List<OrderMaterialRelation>> orderMaterialRelations = new ConcurrentHashMap<>();
}
