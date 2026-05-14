package com.production.scheduler.service;

import com.production.scheduler.model.ProductionProcess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProcessService {
    @Autowired
    private DataStorage dataStorage;

    public List<ProductionProcess> getAllProcesses() {
        List<ProductionProcess> result = new ArrayList<>();
        for (Object p : dataStorage.processes.values()) {
            result.add((ProductionProcess) p);
        }
        return result;
    }

    public ProductionProcess getProcessById(String id) {
        return (ProductionProcess) dataStorage.processes.get(id);
    }

    public List<ProductionProcess> getProcessesByOrderId(String orderId) {
        List<ProductionProcess> result = new ArrayList<>();
        for (Object p : dataStorage.processes.values()) {
            ProductionProcess process = (ProductionProcess) p;
            if (orderId.equals(process.getOrderId())) {
                result.add(process);
            }
        }
        return result;
    }
}
