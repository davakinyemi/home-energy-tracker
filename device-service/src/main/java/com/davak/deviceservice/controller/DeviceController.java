package com.davak.deviceservice.controller;

import com.davak.deviceservice.dto.DeviceDto;
import com.davak.deviceservice.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/device")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @GetMapping("/{id}")
    private ResponseEntity<DeviceDto> getDeviceById(@PathVariable UUID id) {
        DeviceDto device = deviceService.getDeviceById(id);
        return ResponseEntity.ok().body(device);
    }

    @GetMapping("/all")
    private ResponseEntity<List<DeviceDto>> getDevices() {
        List<DeviceDto> devices = deviceService.getAllDevices();
        return ResponseEntity.ok().body(devices);
    }

    @PostMapping("/create")
    public ResponseEntity<DeviceDto> createDevice(@RequestBody DeviceDto deviceDto) {
        DeviceDto createdDevice = deviceService.createDevice(deviceDto);
        return ResponseEntity.ok().body(createdDevice);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeviceDto> updateDevice(
            @PathVariable UUID id, @RequestBody DeviceDto deviceDto) {
        DeviceDto updatedDevice = deviceService.updateDevice(id, deviceDto);
        return ResponseEntity.ok().body(updatedDevice);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable UUID id) {
        deviceService.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }

}
