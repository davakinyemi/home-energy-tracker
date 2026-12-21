package com.davak.insightservice.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record InsightDto(
        UUID userId,
        String tips,
        double energyUsage
) {
}
