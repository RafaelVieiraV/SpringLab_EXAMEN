package com.web.controller;

import com.domain.Device;
import com.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/josevalenzuela/devices")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;

    @PostMapping
    public ResponseEntity<Device> create(@RequestBody Device device) {
        return ResponseEntity.ok(deviceService.save(device));
    }

    @GetMapping
    public List<Device> getAll() {
        return deviceService.findAllActive();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deviceService.deleteLogically(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Device> search(@RequestParam String category) {
        return deviceService.searchByCategory(category);
    }

    @GetMapping("/low-stock")
    public List<Device> getLowStock() {
        return deviceService.getLowStock();
    }
}