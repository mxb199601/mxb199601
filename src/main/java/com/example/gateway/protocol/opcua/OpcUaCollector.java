package com.example.gateway.protocol.opcua;

import com.example.gateway.common.enums.ProtocolType;
import com.example.gateway.device.domain.Device;
import com.example.gateway.device.domain.Point;
import com.example.gateway.protocol.api.ProtocolCollectResult;
import com.example.gateway.protocol.api.ProtocolCollector;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class OpcUaCollector implements ProtocolCollector {

    @Override
    public ProtocolType supports() {
        return ProtocolType.OPC_UA;
    }

    @Override
    public List<ProtocolCollectResult> collect(Device device, List<Point> points) {
        return List.of();
    }
}
