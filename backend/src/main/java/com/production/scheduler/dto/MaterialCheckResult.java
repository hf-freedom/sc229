package com.production.scheduler.dto;

public class MaterialCheckResult {
    private String materialId;
    private String materialName;
    private Integer requiredQuantity;
    private Integer availableStock;
    private Integer shortageQuantity;
    private Boolean sufficient;

    public String getMaterialId() { return materialId; }
    public void setMaterialId(String materialId) { this.materialId = materialId; }
    public String getMaterialName() { return materialName; }
    public void setMaterialName(String materialName) { this.materialName = materialName; }
    public Integer getRequiredQuantity() { return requiredQuantity; }
    public void setRequiredQuantity(Integer requiredQuantity) { this.requiredQuantity = requiredQuantity; }
    public Integer getAvailableStock() { return availableStock; }
    public void setAvailableStock(Integer availableStock) { this.availableStock = availableStock; }
    public Integer getShortageQuantity() { return shortageQuantity; }
    public void setShortageQuantity(Integer shortageQuantity) { this.shortageQuantity = shortageQuantity; }
    public Boolean getSufficient() { return sufficient; }
    public void setSufficient(Boolean sufficient) { this.sufficient = sufficient; }
}
