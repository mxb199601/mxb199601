package com.example.gateway.storage.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.gateway.common.enums.CollectQuality;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("point_value")
public class PointValue {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long deviceId;
    private Long pointId;
    private String valueText;
    private BigDecimal valueNum;
    private Boolean valueBool;
    private CollectQuality quality;
    private LocalDateTime collectTime;
    private String sourceProtocol;
    private String sourcePath;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDeviceId() { return deviceId; }
    public void setDeviceId(Long deviceId) { this.deviceId = deviceId; }
    public Long getPointId() { return pointId; }
    public void setPointId(Long pointId) { this.pointId = pointId; }
    public String getValueText() { return valueText; }
    public void setValueText(String valueText) { this.valueText = valueText; }
    public BigDecimal getValueNum() { return valueNum; }
    public void setValueNum(BigDecimal valueNum) { this.valueNum = valueNum; }
    public Boolean getValueBool() { return valueBool; }
    public void setValueBool(Boolean valueBool) { this.valueBool = valueBool; }
    public CollectQuality getQuality() { return quality; }
    public void setQuality(CollectQuality quality) { this.quality = quality; }
    public LocalDateTime getCollectTime() { return collectTime; }
    public void setCollectTime(LocalDateTime collectTime) { this.collectTime = collectTime; }
    public String getSourceProtocol() { return sourceProtocol; }
    public void setSourceProtocol(String sourceProtocol) { this.sourceProtocol = sourceProtocol; }
    public String getSourcePath() { return sourcePath; }
    public void setSourcePath(String sourcePath) { this.sourcePath = sourcePath; }
}
