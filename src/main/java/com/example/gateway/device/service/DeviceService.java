package com.example.gateway.device.service;

import com.example.gateway.common.enums.CollectTaskStatus;
import com.example.gateway.device.domain.Device;
import com.example.gateway.device.domain.Point;
import com.example.gateway.device.dto.DeviceCreateRequest;
import com.example.gateway.device.dto.PointCreateRequest;
import com.example.gateway.device.mapper.DeviceMapper;
import com.example.gateway.device.mapper.PointMapper;
import com.example.gateway.runtime.domain.CollectTask;
import com.example.gateway.runtime.mapper.CollectTaskMapper;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeviceService {

    private final DeviceMapper deviceMapper;
    private final PointMapper pointMapper;
    private final CollectTaskMapper collectTaskMapper;

    public DeviceService(DeviceMapper deviceMapper, PointMapper pointMapper, CollectTaskMapper collectTaskMapper) {
        this.deviceMapper = deviceMapper;
        this.pointMapper = pointMapper;
        this.collectTaskMapper = collectTaskMapper;
    }

    @Transactional
    public Device createDevice(DeviceCreateRequest request) {
        Device device = new Device();
        device.setName(request.name());
        device.setProtocolType(request.protocolType());
        device.setStatus("NEW");
        device.setConnectionConfig(request.connectionConfig());
        device.setEnabled(true);
        device.setCreatedAt(LocalDateTime.now());
        device.setUpdatedAt(LocalDateTime.now());
        deviceMapper.insert(device);

        CollectTask task = new CollectTask();
        task.setDeviceId(device.getId());
        task.setTaskStatus(CollectTaskStatus.STOPPED);
        task.setRetryCount(0);
        task.setUpdatedAt(LocalDateTime.now());
        collectTaskMapper.insert(task);
        return device;
    }

    @Transactional
    public Point createPoint(Long deviceId, PointCreateRequest request) {
        Point point = new Point();
        point.setDeviceId(deviceId);
        point.setPointCode(request.pointCode());
        point.setPointName(request.pointName());
        point.setAddress(request.address());
        point.setDataType(request.dataType());
        point.setUnit(request.unit());
        point.setScanRate(request.scanRate());
        point.setEnabled(true);
        point.setCreatedAt(LocalDateTime.now());
        point.setUpdatedAt(LocalDateTime.now());
        pointMapper.insert(point);
        return point;
    }

    public List<Device> listDevices() {
        return deviceMapper.selectList(null);
    }
}
