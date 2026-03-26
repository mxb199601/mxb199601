package com.example.gateway.web.controller;

import com.example.gateway.device.domain.Device;
import com.example.gateway.device.service.DeviceService;
import com.example.gateway.web.view.AdminDashboardView;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AdminPageController {

    private final DeviceService deviceService;

    public AdminPageController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping("/admin")
    public String dashboard(Model model) {
        model.addAttribute("view", new AdminDashboardView(deviceService.listDevices().size(), 0, List.of()));
        return "dashboard";
    }

    @GetMapping("/admin/devices")
    public String devices(Model model) {
        model.addAttribute("devices", deviceService.listDevices());
        return "devices";
    }

    @GetMapping("/admin/devices/{deviceId}")
    public String deviceDetail(@PathVariable Long deviceId, Model model) {
        model.addAttribute("deviceId", deviceId);
        return "device-detail";
    }
}
