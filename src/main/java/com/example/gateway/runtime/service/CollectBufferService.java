package com.example.gateway.runtime.service;

import com.example.gateway.common.model.CollectedPoint;
import java.util.List;

public interface CollectBufferService {

    void enqueue(CollectedPoint point);

    List<CollectedPoint> drainBatch();
}
