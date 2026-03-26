package com.example.gateway.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gateway.device.domain.Point;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PointMapper extends BaseMapper<Point> {
}
