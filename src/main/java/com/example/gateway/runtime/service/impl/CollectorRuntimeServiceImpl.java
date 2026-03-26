package com.example.gateway.runtime.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.gateway.common.enums.CollectTaskStatus;
import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.device.domain.Device;
import com.example.gateway.device.domain.Point;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.normalization.CollectDataNormalizer;
import com.example.gateway.protocol.api.ProtocolCollectResult;
import com.example.gateway.protocol.api.ProtocolCollector;
import com.example.gateway.protocol.api.ProtocolCollectorFactory;
import com.example.gateway.protocol.config.ProtocolProperties;
import com.example.gateway.runtime.domain.CollectTask;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import com.example.gateway.runtime.service.CollectBufferService;
import com.example.gateway.runtime.service.CollectLogService;
import com.example.gateway.runtime.service.CollectorRuntimeService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CollectorRuntimeServiceImpl implements CollectorRuntimeService {

    private final PointMapper pointMapper;
    private final CollectTaskMapper collectTaskMapper;
    private final ProtocolCollectorFactory collectorFactory;
    private final CollectBufferService bufferService;
    private final CollectLogService logService;
    private final CollectDataNormalizer normalizer;
    private final long reconnectDelayMs;

    public CollectorRuntimeServiceImpl(
            PointMapper pointMapper,
            CollectTaskMapper collectTaskMapper,
            ProtocolCollectorFactory collectorFactory,
            CollectBufferService bufferService,
            CollectLogService logService,
            CollectDataNormalizer normalizer,
            ProtocolProperties properties
    ) {
        this.pointMapper = pointMapper;
        this.collectTaskMapper = collectTaskMapper;
        this.collectorFactory = collectorFactory;
        this.bufferService = bufferService;
        this.logService = logService;
        this.normalizer = normalizer;
        this.reconnectDelayMs = properties.getReconnectDelayMs();
    }

    @Override
    public void runDeviceCollection(Device device) {
        CollectTask runningTask = new CollectTask();
        runningTask.setDeviceId(device.getId());
        runningTask.setTaskStatus(CollectTaskStatus.RUNNING);
        runningTask.setUpdatedAt(LocalDateTime.now());
        collectTaskMapper.updateById(runningTask);

        try {
            List<Point> points = pointMapper.selectList(new LambdaQueryWrapper<Point>()
                    .eq(Point::getDeviceId, device.getId())
                    .eq(Point::getEnabled, true));
            ProtocolCollector collector = collectorFactory.getCollector(device.getProtocolType());
            collector.connect(device);
            List<ProtocolCollectResult> results = collector.collect(device, points);
            CollectTask successTask = new CollectTask();
            successTask.setDeviceId(device.getId());
            successTask.setTaskStatus(CollectTaskStatus.RUNNING);
            successTask.setLastCollectTime(LocalDateTime.now());
            successTask.setLastSuccessTime(LocalDateTime.now());
            successTask.setErrorMessage(null);
            successTask.setUpdatedAt(LocalDateTime.now());
            for (ProtocolCollectResult result : results) {
                CollectedPoint point = normalizer.normalize(result);
                bufferService.enqueue(point);
            }
            collectTaskMapper.updateById(successTask);
        } catch (Exception ex) {
            CollectTask errorTask = new CollectTask();
            errorTask.setDeviceId(device.getId());
            errorTask.setTaskStatus(CollectTaskStatus.ERROR);
            errorTask.setErrorMessage(ex.getMessage());
            errorTask.setUpdatedAt(LocalDateTime.now());
            collectTaskMapper.updateById(errorTask);
            logService.error(device.getId(), "RUNTIME", ex.getMessage());
        }
    }

    public long getReconnectDelayMs() {
        return reconnectDelayMs;
    }
}
