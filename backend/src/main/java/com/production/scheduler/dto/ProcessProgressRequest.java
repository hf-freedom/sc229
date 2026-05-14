package com.production.scheduler.dto;

public class ProcessProgressRequest {
    private String processId;
    private Integer completedQuantity;

    public String getProcessId() { return processId; }
    public void setProcessId(String processId) { this.processId = processId; }
    public Integer getCompletedQuantity() { return completedQuantity; }
    public void setCompletedQuantity(Integer completedQuantity) { this.completedQuantity = completedQuantity; }
}
