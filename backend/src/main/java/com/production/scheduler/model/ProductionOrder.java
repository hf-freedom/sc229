package com.production.scheduler.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductionOrder {
    private String id;
    private String productName;
    private Integer quantity;
    private Integer completedQuantity = 0;
    private LocalDateTime deliveryDate;
    private Integer priority;
    private OrderStatus status = OrderStatus.PENDING;
    private List<ProductionProcess> processes = new ArrayList<>();
    private LocalDateTime createdAt;
    private LocalDateTime scheduledAt;
    private LocalDateTime completedAt;
    private String remark;

    public double getProgress() {
        if (quantity == null || quantity == 0) return 0;
        return (double) completedQuantity / quantity * 100;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Integer getCompletedQuantity() { return completedQuantity; }
    public void setCompletedQuantity(Integer completedQuantity) { this.completedQuantity = completedQuantity; }
    public LocalDateTime getDeliveryDate() { return deliveryDate; }
    public void setDeliveryDate(LocalDateTime deliveryDate) { this.deliveryDate = deliveryDate; }
    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public List<ProductionProcess> getProcesses() { return processes; }
    public void setProcesses(List<ProductionProcess> processes) { this.processes = processes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}
