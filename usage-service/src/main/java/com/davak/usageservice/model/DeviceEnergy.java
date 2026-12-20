package com.davak.usageservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceEnergy {
    private UUID deviceId;
    private double energyConsumed;
    private UUID userId;
}
