package com.production.scheduler.model;

public class Statistics {
    private Double orderCompletionRate;
    private Double deviceUtilizationRate;
    private Integer abnormalStopCount;
    private Integer delayedOrderCount;
    private Integer totalOrderCount;
    private Integer completedOrderCount;
    private Integer totalDeviceCount;
    private Integer runningDeviceCount;

    public Double getOrderCompletionRate() { return orderCompletionRate; }
    public void setOrderCompletionRate(Double orderCompletionRate) { this.orderCompletionRate = orderCompletionRate; }
    public Double getDeviceUtilizationRate() { return deviceUtilizationRate; }
    public void setDeviceUtilizationRate(Double deviceUtilizationRate) { this.deviceUtilizationRate = deviceUtilizationRate; }
    public Integer getAbnormalStopCount() { return abnormalStopCount; }
    public void setAbnormalStopCount(Integer abnormalStopCount) { this.abnormalStopCount = abnormalStopCount; }
    public Integer getDelayedOrderCount() { return delayedOrderCount; }
    public void setDelayedOrderCount(Integer delayedOrderCount) { this.delayedOrderCount = delayedOrderCount; }
    public Integer getTotalOrderCount() { return totalOrderCount; }
    public void setTotalOrderCount(Integer totalOrderCount) { this.totalOrderCount = totalOrderCount; }
    public Integer getCompletedOrderCount() { return completedOrderCount; }
    public void setCompletedOrderCount(Integer completedOrderCount) { this.completedOrderCount = completedOrderCount; }
    public Integer getTotalDeviceCount() { return totalDeviceCount; }
    public void setTotalDeviceCount(Integer totalDeviceCount) { this.totalDeviceCount = totalDeviceCount; }
    public Integer getRunningDeviceCount() { return runningDeviceCount; }
    public void setRunningDeviceCount(Integer runningDeviceCount) { this.runningDeviceCount = runningDeviceCount; }
}
