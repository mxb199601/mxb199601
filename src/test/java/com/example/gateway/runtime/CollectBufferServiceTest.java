package com.example.gateway.runtime;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.gateway.common.enums.CollectQuality;
import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.runtime.service.impl.CollectBufferServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class CollectBufferServiceTest {

    @Test
    void flushesConfiguredBatchSize() {
        CollectBufferServiceImpl service = new CollectBufferServiceImpl(2);
        service.enqueue(new CollectedPoint(1L, 1L, "p1", 1, "INT", LocalDateTime.now(), CollectQuality.GOOD, "MODBUS", "40001"));
        service.enqueue(new CollectedPoint(1L, 2L, "p2", 2, "INT", LocalDateTime.now(), CollectQuality.GOOD, "MODBUS", "40002"));

        List<CollectedPoint> batch = service.drainBatch();

        assertThat(batch).hasSize(2);
        assertThat(service.drainBatch()).isEmpty();
    }
}
