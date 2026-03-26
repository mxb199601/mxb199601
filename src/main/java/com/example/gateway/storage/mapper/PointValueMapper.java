package com.example.gateway.storage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.gateway.storage.domain.PointValue;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PointValueMapper extends BaseMapper<PointValue> {
}
