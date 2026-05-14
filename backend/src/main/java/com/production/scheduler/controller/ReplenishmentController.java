package com.production.scheduler.controller;

import com.production.scheduler.model.ReplenishmentTask;
import com.production.scheduler.service.ReplenishmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/replenishment")
@CrossOrigin(origins = "*")
public class ReplenishmentController {
    @Autowired
    private ReplenishmentService replenishmentService;

    @PostMapping
    public ResponseEntity<ReplenishmentTask> createReplenishmentTask(@RequestBody Map<String, String> request) {
        String orderId = request.get("orderId");
        String reason = request.get("reason");
        ReplenishmentTask task = replenishmentService.createReplenishmentTask(orderId, reason);
        return task != null ? ResponseEntity.ok(task) : ResponseEntity.badRequest().build();
    }

    @GetMapping
    public ResponseEntity<List<ReplenishmentTask>> getAllTasks() {
        return ResponseEntity.ok(replenishmentService.getAllTasks());
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<ReplenishmentTask> completeTask(@PathVariable String id) {
        ReplenishmentTask task = replenishmentService.completeTask(id);
        return task != null ? ResponseEntity.ok(task) : ResponseEntity.notFound().build();
    }
}
