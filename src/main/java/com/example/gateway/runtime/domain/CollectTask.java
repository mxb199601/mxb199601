package com.example.gateway.runtime.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.gateway.common.enums.CollectTaskStatus;
import java.time.LocalDateTime;

@TableName("collect_task")
public class CollectTask {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long deviceId;
    private CollectTaskStatus taskStatus;
    private LocalDateTime lastCollectTime;
    private LocalDateTime lastSuccessTime;
    private String errorMessage;
    private Integer retryCount;
    private LocalDateTime updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDeviceId() { return deviceId; }
    public void setDeviceId(Long deviceId) { this.deviceId = deviceId; }
    public CollectTaskStatus getTaskStatus() { return taskStatus; }
    public void setTaskStatus(CollectTaskStatus taskStatus) { this.taskStatus = taskStatus; }
    public LocalDateTime getLastCollectTime() { return lastCollectTime; }
    public void setLastCollectTime(LocalDateTime lastCollectTime) { this.lastCollectTime = lastCollectTime; }
    public LocalDateTime getLastSuccessTime() { return lastSuccessTime; }
    public void setLastSuccessTime(LocalDateTime lastSuccessTime) { this.lastSuccessTime = lastSuccessTime; }
    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }
    public Integer getRetryCount() { return retryCount; }
    public void setRetryCount(Integer retryCount) { this.retryCount = retryCount; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
