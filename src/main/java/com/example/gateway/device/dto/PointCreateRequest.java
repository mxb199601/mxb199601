package com.example.gateway.device.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PointCreateRequest(
        @NotBlank String pointCode,
        @NotBlank String pointName,
        @NotBlank String address,
        @NotBlank String dataType,
        String unit,
        @NotNull @Min(100) Integer scanRate
) {
}
