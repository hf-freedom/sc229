package com.production.scheduler.controller;

import com.production.scheduler.dto.MaterialValidationResponse;
import com.production.scheduler.dto.ScheduleRequest;
import com.production.scheduler.model.OrderMaterialRelation;
import com.production.scheduler.model.ProductionOrder;
import com.production.scheduler.service.OrderService;
import com.production.scheduler.service.SchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private SchedulerService schedulerService;

    @PostMapping
    public ResponseEntity<ProductionOrder> createOrder(@RequestBody ProductionOrder order) {
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping
    public ResponseEntity<List<ProductionOrder>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductionOrder> getOrderById(@PathVariable String id) {
        ProductionOrder order = orderService.getOrderById(id);
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductionOrder> updateOrder(@PathVariable String id, @RequestBody ProductionOrder order) {
        ProductionOrder updated = orderService.updateOrder(id, order);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable String id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/materials")
    public ResponseEntity<Void> setOrderMaterials(@PathVariable String id, @RequestBody List<OrderMaterialRelation> relations) {
        for (OrderMaterialRelation relation : relations) {
            relation.setOrderId(id);
        }
        orderService.setOrderMaterials(id, relations);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/materials")
    public ResponseEntity<List<OrderMaterialRelation>> getOrderMaterials(@PathVariable String id) {
        return ResponseEntity.ok(orderService.getOrderMaterials(id));
    }

    @PostMapping("/schedule")
    public ResponseEntity<ProductionOrder> scheduleOrder(@RequestBody ScheduleRequest request) {
        ProductionOrder order = schedulerService.scheduleOrder(request.getOrderId());
        return order != null ? ResponseEntity.ok(order) : ResponseEntity.notFound().build();
    }

    @PostMapping("/auto-schedule")
    public ResponseEntity<List<ProductionOrder>> autoSchedule() {
        return ResponseEntity.ok(schedulerService.autoSchedule());
    }

    @GetMapping("/{id}/validate-materials")
    public ResponseEntity<MaterialValidationResponse> validateMaterials(@PathVariable String id) {
        return ResponseEntity.ok(orderService.validateMaterials(id));
    }
}
