package com.production.scheduler.controller;

import com.production.scheduler.dto.ProcessProgressRequest;
import com.production.scheduler.model.ProductionProcess;
import com.production.scheduler.service.ProcessService;
import com.production.scheduler.service.SchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/processes")
@CrossOrigin(origins = "*")
public class ProcessController {
    @Autowired
    private ProcessService processService;
    @Autowired
    private SchedulerService schedulerService;

    @GetMapping
    public ResponseEntity<List<ProductionProcess>> getAllProcesses() {
        return ResponseEntity.ok(processService.getAllProcesses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductionProcess> getProcessById(@PathVariable String id) {
        ProductionProcess process = processService.getProcessById(id);
        return process != null ? ResponseEntity.ok(process) : ResponseEntity.notFound().build();
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<ProductionProcess>> getProcessesByOrderId(@PathVariable String orderId) {
        return ResponseEntity.ok(processService.getProcessesByOrderId(orderId));
    }

    @PostMapping("/progress")
    public ResponseEntity<Void> updateProcessProgress(@RequestBody ProcessProgressRequest request) {
        try {
            schedulerService.updateProcessProgress(request.getProcessId(), request.getCompletedQuantity());
            return ResponseEntity.ok().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}/can-start")
    public ResponseEntity<Boolean> canStartProcess(@PathVariable String id) {
        return ResponseEntity.ok(schedulerService.canStartProcess(id));
    }
}
