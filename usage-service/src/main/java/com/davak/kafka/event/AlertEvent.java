package com.davak.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
