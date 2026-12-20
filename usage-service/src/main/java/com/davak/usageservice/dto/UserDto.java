package com.davak.usageservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record UserDto(
        UUID id,
        String name,
        String surname,
        String email,
        String address,
        boolean alert,
        double energyAlertThreshold
) {
}
