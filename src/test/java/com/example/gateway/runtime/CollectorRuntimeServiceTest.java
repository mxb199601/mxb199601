package com.example.gateway.runtime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.gateway.common.enums.CollectTaskStatus;
import com.example.gateway.common.enums.ProtocolType;
import com.example.gateway.device.domain.Device;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.normalization.CollectDataNormalizer;
import com.example.gateway.protocol.api.ProtocolCollector;
import com.example.gateway.protocol.api.ProtocolCollectorFactory;
import com.example.gateway.protocol.config.ProtocolProperties;
import com.example.gateway.protocol.modbus.ModbusCollector;
import com.example.gateway.protocol.mqtt.MqttCollector;
import com.example.gateway.protocol.opcua.OpcUaCollector;
import com.example.gateway.runtime.domain.CollectTask;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import com.example.gateway.runtime.service.CollectBufferService;
import com.example.gateway.runtime.service.CollectLogService;
import com.example.gateway.runtime.service.impl.CollectorRuntimeServiceImpl;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;

class CollectorRuntimeServiceTest {

    @Test
    void resolvesCollectorByProtocolType() {
        ProtocolCollector modbusCollector = mock(ProtocolCollector.class);
        when(modbusCollector.supports()).thenReturn(ProtocolType.MODBUS);

        ProtocolCollectorFactory factory = new ProtocolCollectorFactory(List.of(modbusCollector));

        assertThat(factory.getCollector(ProtocolType.MODBUS)).isSameAs(modbusCollector);
    }

    @Test
    void modbusCollectorDeclaresSupportedProtocol() {
        assertThat(new ModbusCollector().supports()).isEqualTo(ProtocolType.MODBUS);
    }

    @Test
    void opcCollectorDeclaresSupportedProtocol() {
        assertThat(new OpcUaCollector().supports()).isEqualTo(ProtocolType.OPC_UA);
    }

    @Test
    void mqttCollectorDeclaresSupportedProtocol() {
        assertThat(new MqttCollector().supports()).isEqualTo(ProtocolType.MQTT);
    }

    @Test
    void marksTaskErrorWhenCollectorThrows() {
        Device device = new Device();
        device.setId(1L);
        device.setProtocolType(ProtocolType.MODBUS);

        ProtocolCollector collector = mock(ProtocolCollector.class);
        when(collector.supports()).thenReturn(ProtocolType.MODBUS);
        when(collector.collect(device, List.of())).thenThrow(new RuntimeException("connect timeout"));

        CollectTaskMapper taskMapper = mock(CollectTaskMapper.class);
        PointMapper pointMapper = mock(PointMapper.class);
        when(pointMapper.selectList(ArgumentMatchers.any())).thenReturn(List.of());
        ProtocolCollectorFactory factory = new ProtocolCollectorFactory(List.of(collector));
        CollectBufferService bufferService = mock(CollectBufferService.class);
        CollectLogService logService = mock(CollectLogService.class);
        CollectDataNormalizer normalizer = new CollectDataNormalizer();
        ProtocolProperties properties = new ProtocolProperties();
        properties.setReconnectDelayMs(5000);

        CollectorRuntimeServiceImpl service = new CollectorRuntimeServiceImpl(
                pointMapper, taskMapper, factory, bufferService, logService, normalizer, properties
        );

        service.runDeviceCollection(device);

        verify(taskMapper).updateById(ArgumentMatchers.<CollectTask>argThat(task -> task.getTaskStatus() == CollectTaskStatus.ERROR));
        verify(logService).error(eq(1L), eq("RUNTIME"), contains("connect timeout"));
    }
}
