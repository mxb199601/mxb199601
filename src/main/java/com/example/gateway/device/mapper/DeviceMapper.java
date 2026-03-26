package com.example.gateway.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gateway.device.domain.Device;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DeviceMapper extends BaseMapper<Device> {
}
