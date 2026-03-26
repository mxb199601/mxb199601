package com.example.gateway.protocol.api;

import com.example.gateway.common.enums.CollectQuality;
import java.time.LocalDateTime;

public record ProtocolCollectResult(
        Long deviceId,
        Long pointId,
        String pointCode,
        Object value,
        String valueType,
        LocalDateTime collectTime,
        CollectQuality quality,
        String sourceProtocol,
        String sourcePath
) {
}
