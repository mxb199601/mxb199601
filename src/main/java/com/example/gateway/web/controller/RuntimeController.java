package com.example.gateway.web.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/runtime")
public class RuntimeController {

    @PostMapping("/{deviceId}/run")
    public String run(@PathVariable Long deviceId) {
        return "accepted:" + deviceId;
    }
}
