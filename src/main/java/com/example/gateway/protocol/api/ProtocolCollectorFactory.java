package com.example.gateway.protocol.api;

import com.example.gateway.common.enums.ProtocolType;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class ProtocolCollectorFactory {

    private final Map<ProtocolType, ProtocolCollector> collectors = new EnumMap<>(ProtocolType.class);

    public ProtocolCollectorFactory(List<ProtocolCollector> protocolCollectors) {
        for (ProtocolCollector collector : protocolCollectors) {
            collectors.put(collector.supports(), collector);
        }
    }

    public ProtocolCollector getCollector(ProtocolType protocolType) {
        ProtocolCollector collector = collectors.get(protocolType);
        if (collector == null) {
            throw new IllegalArgumentException("Unsupported protocol: " + protocolType);
        }
        return collector;
    }
}
