package com.example.gateway.runtime.service.impl;

import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.protocol.config.ProtocolProperties;
import com.example.gateway.runtime.service.CollectBufferService;
import com.example.gateway.storage.domain.PointValue;
import com.example.gateway.storage.mapper.PointValueMapper;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollectBufferServiceImpl implements CollectBufferService {

    private final int batchSize;
    private final BlockingQueue<CollectedPoint> queue = new LinkedBlockingQueue<>();
    private final PointValueMapper pointValueMapper;

    @Autowired
    public CollectBufferServiceImpl(ProtocolProperties properties, PointValueMapper pointValueMapper) {
        this.batchSize = properties.getFlushBatchSize();
        this.pointValueMapper = pointValueMapper;
    }

    public CollectBufferServiceImpl(int batchSize) {
        this.batchSize = batchSize;
        this.pointValueMapper = null;
    }

    @Override
    public void enqueue(CollectedPoint point) {
        queue.offer(point);
    }

    @Override
    public List<CollectedPoint> drainBatch() {
        List<CollectedPoint> batch = new ArrayList<>(batchSize);
        queue.drainTo(batch, batchSize);
        if (pointValueMapper != null) {
            batch.stream().map(this::toPointValue).forEach(pointValueMapper::insert);
        }
        return batch;
    }

    private PointValue toPointValue(CollectedPoint point) {
        PointValue value = new PointValue();
        value.setDeviceId(point.deviceId());
        value.setPointId(point.pointId());
        value.setQuality(point.quality());
        value.setCollectTime(point.collectTime());
        value.setSourceProtocol(point.sourceProtocol());
        value.setSourcePath(point.sourcePath());
        if (point.value() instanceof Number number) {
            value.setValueNum(new BigDecimal(number.toString()));
        } else if (point.value() instanceof Boolean bool) {
            value.setValueBool(bool);
        } else if (point.value() != null) {
            value.setValueText(point.value().toString());
        }
        return value;
    }
}
