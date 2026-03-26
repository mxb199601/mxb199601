package com.example.gateway.normalization;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.gateway.common.enums.CollectQuality;
import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.protocol.api.ProtocolCollectResult;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class CollectDataNormalizerTest {

    private final CollectDataNormalizer normalizer = new CollectDataNormalizer();

    @Test
    void convertsRawProtocolResultToUnifiedPoint() {
        LocalDateTime now = LocalDateTime.now();
        ProtocolCollectResult result = new ProtocolCollectResult(
                1L,
                2L,
                "temperature",
                36.5,
                "DOUBLE",
                now,
                CollectQuality.GOOD,
                "MODBUS",
                "holding-register:40001"
        );

        CollectedPoint point = normalizer.normalize(result);

        assertThat(point.deviceId()).isEqualTo(1L);
        assertThat(point.pointCode()).isEqualTo("temperature");
        assertThat(point.value()).isEqualTo(36.5);
        assertThat(point.valueType()).isEqualTo("DOUBLE");
        assertThat(point.collectTime()).isEqualTo(now);
        assertThat(point.quality()).isEqualTo(CollectQuality.GOOD);
        assertThat(point.sourceProtocol()).isEqualTo("MODBUS");
        assertThat(point.sourcePath()).isEqualTo("holding-register:40001");
    }
}
