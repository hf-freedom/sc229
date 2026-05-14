package com.production.scheduler.service;

import com.production.scheduler.model.Material;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class MaterialService {
    @Autowired
    private DataStorage dataStorage;

    public Material createMaterial(Material material) {
        material.setId(UUID.randomUUID().toString());
        material.setUpdatedAt(LocalDateTime.now());
        material.setReservedStock(0);
        dataStorage.materials.put(material.getId(), material);
        return material;
    }

    public List<Material> getAllMaterials() {
        return new ArrayList<>(dataStorage.materials.values());
    }

    public Material getMaterialById(String id) {
        return dataStorage.materials.get(id);
    }

    public Material updateMaterial(String id, Material material) {
        Material existing = dataStorage.materials.get(id);
        if (existing != null) {
            existing.setName(material.getName());
            existing.setCode(material.getCode());
            existing.setStock(material.getStock());
            existing.setSafetyStock(material.getSafetyStock());
            existing.setUnit(material.getUnit());
            existing.setUpdatedAt(LocalDateTime.now());
        }
        return existing;
    }

    public void deleteMaterial(String id) {
        dataStorage.materials.remove(id);
    }
}
