package com.production.scheduler.dto;

import java.util.List;

public class MaterialValidationResponse {
    private Boolean allSufficient;
    private String orderId;
    private List<MaterialCheckResult> results;

    public Boolean getAllSufficient() { return allSufficient; }
    public void setAllSufficient(Boolean allSufficient) { this.allSufficient = allSufficient; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public List<MaterialCheckResult> getResults() { return results; }
    public void setResults(List<MaterialCheckResult> results) { this.results = results; }
}
