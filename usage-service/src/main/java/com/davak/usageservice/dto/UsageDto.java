package com.davak.usageservice.dto;

import lombok.Builder;

import java.util.List;
import java.util.UUID;

@Builder
public record UsageDto(
        UUID userId,
        List<DeviceDto> devices
) {
}
