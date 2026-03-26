package com.example.gateway.common.model;

import com.example.gateway.common.enums.CollectQuality;
import java.time.LocalDateTime;

public record CollectedPoint(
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
