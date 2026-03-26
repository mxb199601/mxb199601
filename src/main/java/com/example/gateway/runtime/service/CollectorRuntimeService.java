package com.example.gateway.runtime.service;

import com.example.gateway.device.domain.Device;

public interface CollectorRuntimeService {

    void runDeviceCollection(Device device);
}
