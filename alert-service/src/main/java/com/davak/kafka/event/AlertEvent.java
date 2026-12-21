package com.davak.kafka.event;

import lombok.Builder;

import java.util.UUID;

@Builder
public record AlertEvent(
        UUID userId,
        String message,
        double threshold,
        double energyConsumed,
        String email
) {
}
