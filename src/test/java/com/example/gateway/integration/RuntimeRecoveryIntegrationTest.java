package com.example.gateway.integration;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.gateway.common.enums.CollectQuality;
import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.runtime.service.impl.CollectBufferServiceImpl;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class RuntimeRecoveryIntegrationTest {

    @Test
    void bufferRetainsQueuedItemsBeforeDrain() {
        CollectBufferServiceImpl buffer = new CollectBufferServiceImpl(10);
        buffer.enqueue(new CollectedPoint(
                1L, 1L, "temperature", 42, "INT", LocalDateTime.now(),
                CollectQuality.GOOD, "MODBUS", "40001"
        ));

        assertThat(buffer.drainBatch()).hasSize(1);
    }
}
