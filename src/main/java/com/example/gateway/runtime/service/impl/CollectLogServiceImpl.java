package com.example.gateway.runtime.service.impl;

import com.example.gateway.runtime.service.CollectLogService;
import com.example.gateway.storage.domain.CollectLog;
import com.example.gateway.storage.mapper.CollectLogMapper;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class CollectLogServiceImpl implements CollectLogService {

    private final CollectLogMapper collectLogMapper;

    public CollectLogServiceImpl(CollectLogMapper collectLogMapper) {
        this.collectLogMapper = collectLogMapper;
    }

    @Override
    public void info(Long deviceId, String category, String message) {
        save(deviceId, "INFO", category, message);
    }

    @Override
    public void error(Long deviceId, String category, String message) {
        save(deviceId, "ERROR", category, message);
    }

    private void save(Long deviceId, String level, String category, String message) {
        CollectLog log = new CollectLog();
        log.setDeviceId(deviceId);
        log.setLevel(level);
        log.setCategory(category);
        log.setMessage(message);
        log.setCreatedAt(LocalDateTime.now());
        collectLogMapper.insert(log);
    }
}
