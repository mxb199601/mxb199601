package com.example.gateway.runtime.service;

public interface CollectLogService {

    void info(Long deviceId, String category, String message);

    void error(Long deviceId, String category, String message);
}
