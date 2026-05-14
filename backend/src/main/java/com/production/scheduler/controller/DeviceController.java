package com.production.scheduler.controller;

import com.production.scheduler.dto.DeviceStatusRequest;
import com.production.scheduler.model.Device;
import com.production.scheduler.model.DeviceStatus;
import com.production.scheduler.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@CrossOrigin(origins = "*")
public class DeviceController {
    @Autowired
    private DeviceService deviceService;

    @PostMapping
    public ResponseEntity<Device> createDevice(@RequestBody Device device) {
        return ResponseEntity.ok(deviceService.createDevice(device));
    }

    @GetMapping
    public ResponseEntity<List<Device>> getAllDevices() {
        return ResponseEntity.ok(deviceService.getAllDevices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Device> getDeviceById(@PathVariable String id) {
        Device device = deviceService.getDeviceById(id);
        return device != null ? ResponseEntity.ok(device) : ResponseEntity.notFound().build();
    }

    @PostMapping("/status")
    public ResponseEntity<Device> updateDeviceStatus(@RequestBody DeviceStatusRequest request) {
        DeviceStatus status = DeviceStatus.valueOf(request.getStatus());
        Device device = deviceService.updateDeviceStatus(request.getDeviceId(), status, request.getReason());
        return device != null ? ResponseEntity.ok(device) : ResponseEntity.notFound().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<Device>> getAvailableDevices() {
        return ResponseEntity.ok(deviceService.getAvailableDevices());
    }
}
