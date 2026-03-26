package com.example.gateway.normalization;

import com.example.gateway.common.model.CollectedPoint;
import com.example.gateway.protocol.api.ProtocolCollectResult;
import org.springframework.stereotype.Component;

@Component
public class CollectDataNormalizer {

    public CollectedPoint normalize(ProtocolCollectResult result) {
        return new CollectedPoint(
                result.deviceId(),
                result.pointId(),
                result.pointCode(),
                result.value(),
                result.valueType(),
                result.collectTime(),
                result.quality(),
                result.sourceProtocol(),
                result.sourcePath()
        );
    }
}
