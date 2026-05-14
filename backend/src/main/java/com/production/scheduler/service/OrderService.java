package com.production.scheduler.service;

import com.production.scheduler.dto.MaterialCheckResult;
import com.production.scheduler.dto.MaterialValidationResponse;
import com.production.scheduler.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private DataStorage dataStorage;

    public ProductionOrder createOrder(ProductionOrder order) {
        order.setId(UUID.randomUUID().toString());
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setCompletedQuantity(0);
        dataStorage.orders.put(order.getId(), order);
        return order;
    }

    public List<ProductionOrder> getAllOrders() {
        return new ArrayList<>(dataStorage.orders.values());
    }

    public ProductionOrder getOrderById(String id) {
        return dataStorage.orders.get(id);
    }

    public ProductionOrder updateOrder(String id, ProductionOrder order) {
        ProductionOrder existing = dataStorage.orders.get(id);
        if (existing != null) {
            existing.setProductName(order.getProductName());
            existing.setQuantity(order.getQuantity());
            existing.setDeliveryDate(order.getDeliveryDate());
            existing.setPriority(order.getPriority());
            existing.setRemark(order.getRemark());
        }
        return existing;
    }

    public void deleteOrder(String id) {
        dataStorage.orders.remove(id);
        dataStorage.orderMaterialRelations.remove(id);
    }

    public void setOrderMaterials(String orderId, List<OrderMaterialRelation> relations) {
        dataStorage.orderMaterialRelations.put(orderId, relations);
    }

    public List<OrderMaterialRelation> getOrderMaterials(String orderId) {
        return dataStorage.orderMaterialRelations.getOrDefault(orderId, new ArrayList<>());
    }

    public boolean checkMaterialAvailability(String orderId) {
        List<OrderMaterialRelation> relations = getOrderMaterials(orderId);
        for (OrderMaterialRelation relation : relations) {
            Material material = dataStorage.materials.get(relation.getMaterialId());
            if (material == null || material.getAvailableStock() < relation.getRequiredQuantity()) {
                return false;
            }
        }
        return true;
    }

    public void reserveMaterials(String orderId) {
        List<OrderMaterialRelation> relations = getOrderMaterials(orderId);
        for (OrderMaterialRelation relation : relations) {
            Material material = dataStorage.materials.get(relation.getMaterialId());
            if (material != null) {
                material.setReservedStock(material.getReservedStock() + relation.getRequiredQuantity());
            }
        }
    }

    public void consumeMaterials(String orderId) {
        List<OrderMaterialRelation> relations = getOrderMaterials(orderId);
        for (OrderMaterialRelation relation : relations) {
            Material material = dataStorage.materials.get(relation.getMaterialId());
            if (material != null) {
                material.setReservedStock(material.getReservedStock() - relation.getRequiredQuantity());
                material.setStock(material.getStock() - relation.getRequiredQuantity());
                material.setUpdatedAt(LocalDateTime.now());
            }
        }
    }

    public MaterialValidationResponse validateMaterials(String orderId) {
        MaterialValidationResponse response = new MaterialValidationResponse();
        response.setOrderId(orderId);
        List<MaterialCheckResult> results = new ArrayList<>();
        boolean allSufficient = true;

        List<OrderMaterialRelation> relations = getOrderMaterials(orderId);
        for (OrderMaterialRelation relation : relations) {
            MaterialCheckResult result = new MaterialCheckResult();
            result.setMaterialId(relation.getMaterialId());
            result.setMaterialName(relation.getMaterialName());
            result.setRequiredQuantity(relation.getRequiredQuantity());

            Material material = dataStorage.materials.get(relation.getMaterialId());
            if (material != null) {
                int available = material.getAvailableStock();
                result.setAvailableStock(available);
                int shortage = Math.max(0, relation.getRequiredQuantity() - available);
                result.setShortageQuantity(shortage);
                result.setSufficient(available >= relation.getRequiredQuantity());
                if (available < relation.getRequiredQuantity()) {
                    allSufficient = false;
                }
            } else {
                result.setAvailableStock(0);
                result.setShortageQuantity(relation.getRequiredQuantity());
                result.setSufficient(false);
                allSufficient = false;
            }
            results.add(result);
        }

        response.setAllSufficient(allSufficient);
        response.setResults(results);
        return response;
    }
}
