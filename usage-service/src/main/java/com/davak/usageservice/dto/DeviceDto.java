package com.davak.usageservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record DeviceDto(
        UUID id,
        String name,
        String type,
        String location,
        UUID userId,
        Double energyConsumed
) {
}
