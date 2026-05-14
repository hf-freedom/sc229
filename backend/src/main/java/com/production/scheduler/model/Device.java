package com.production.scheduler.model;

import java.time.LocalDateTime;

public class Device {
    private String id;
    private String name;
    private String code;
    private DeviceStatus status = DeviceStatus.IDLE;
    private Integer capacityPerHour;
    private String currentOrderId;
    private String currentProcessId;
    private LocalDateTime statusUpdatedAt;
    private Integer totalRunningHours = 0;
    private Integer abnormalStopCount = 0;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public DeviceStatus getStatus() { return status; }
    public void setStatus(DeviceStatus status) { this.status = status; }
    public Integer getCapacityPerHour() { return capacityPerHour; }
    public void setCapacityPerHour(Integer capacityPerHour) { this.capacityPerHour = capacityPerHour; }
    public String getCurrentOrderId() { return currentOrderId; }
    public void setCurrentOrderId(String currentOrderId) { this.currentOrderId = currentOrderId; }
    public String getCurrentProcessId() { return currentProcessId; }
    public void setCurrentProcessId(String currentProcessId) { this.currentProcessId = currentProcessId; }
    public LocalDateTime getStatusUpdatedAt() { return statusUpdatedAt; }
    public void setStatusUpdatedAt(LocalDateTime statusUpdatedAt) { this.statusUpdatedAt = statusUpdatedAt; }
    public Integer getTotalRunningHours() { return totalRunningHours; }
    public void setTotalRunningHours(Integer totalRunningHours) { this.totalRunningHours = totalRunningHours; }
    public Integer getAbnormalStopCount() { return abnormalStopCount; }
    public void setAbnormalStopCount(Integer abnormalStopCount) { this.abnormalStopCount = abnormalStopCount; }
}
