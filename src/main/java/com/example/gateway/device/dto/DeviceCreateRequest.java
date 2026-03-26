package com.example.gateway.device.dto;

import com.example.gateway.common.enums.ProtocolType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DeviceCreateRequest(
        @NotBlank String name,
        @NotNull ProtocolType protocolType,
        @NotBlank String connectionConfig
) {
}
