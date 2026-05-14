package com.production.scheduler.controller;

import com.production.scheduler.model.DeliveryAlert;
import com.production.scheduler.service.DeliveryAlertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@CrossOrigin(origins = "*")
public class DeliveryAlertController {
    @Autowired
    private DeliveryAlertService deliveryAlertService;

    @GetMapping
    public ResponseEntity<List<DeliveryAlert>> getAllAlerts() {
        return ResponseEntity.ok(deliveryAlertService.getAllAlerts());
    }

    @PostMapping("/check")
    public ResponseEntity<List<DeliveryAlert>> checkDeliveryAlerts() {
        return ResponseEntity.ok(deliveryAlertService.checkDeliveryAlerts());
    }

    @PostMapping("/{id}/handle")
    public ResponseEntity<DeliveryAlert> handleAlert(@PathVariable String id) {
        DeliveryAlert alert = deliveryAlertService.handleAlert(id);
        return alert != null ? ResponseEntity.ok(alert) : ResponseEntity.notFound().build();
    }
}
