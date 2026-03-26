package com.example.gateway.protocol.api;

import com.example.gateway.common.enums.ProtocolType;
import com.example.gateway.device.domain.Device;
import com.example.gateway.device.domain.Point;
import java.util.List;

public interface ProtocolCollector {

    ProtocolType supports();

    List<ProtocolCollectResult> collect(Device device, List<Point> points);

    default void connect(Device device) {
    }

    default void disconnect(Device device) {
    }
}
