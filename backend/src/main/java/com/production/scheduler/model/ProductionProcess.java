package com.production.scheduler.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductionProcess {
    private String id;
    private String name;
    private Integer sequence;
    private ProcessStatus status = ProcessStatus.PENDING;
    private String deviceId;
    private String orderId;
    private Integer quantity;
    private Integer completedQuantity = 0;
    private List<String> previousProcessIds = new ArrayList<>();
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer estimatedHours;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getSequence() { return sequence; }
    public void setSequence(Integer sequence) { this.sequence = sequence; }
    public ProcessStatus getStatus() { return status; }
    public void setStatus(ProcessStatus status) { this.status = status; }
    public String getDeviceId() { return deviceId; }
    public void setDeviceId(String deviceId) { this.deviceId = deviceId; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Integer getCompletedQuantity() { return completedQuantity; }
    public void setCompletedQuantity(Integer completedQuantity) { this.completedQuantity = completedQuantity; }
    public List<String> getPreviousProcessIds() { return previousProcessIds; }
    public void setPreviousProcessIds(List<String> previousProcessIds) { this.previousProcessIds = previousProcessIds; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    public Integer getEstimatedHours() { return estimatedHours; }
    public void setEstimatedHours(Integer estimatedHours) { this.estimatedHours = estimatedHours; }
}
