package com.example.gateway.web.controller;

import com.example.gateway.device.domain.Device;
import com.example.gateway.device.domain.Point;
import com.example.gateway.device.dto.DeviceCreateRequest;
import com.example.gateway.device.dto.PointCreateRequest;
import com.example.gateway.device.service.DeviceService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping
    public Device createDevice(@Valid @RequestBody DeviceCreateRequest request) {
        return deviceService.createDevice(request);
    }

    @PostMapping("/{deviceId}/points")
    public Point createPoint(@PathVariable Long deviceId, @Valid @RequestBody PointCreateRequest request) {
        return deviceService.createPoint(deviceId, request);
    }

    @GetMapping
    public List<Device> listDevices() {
        return deviceService.listDevices();
    }
}
