package com.davak.insightservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record DeviceDto(
        UUID id,
        String name,
        String type,
        String location,
        double energyConsumed
) {
}
