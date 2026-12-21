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
public class Device {
    UUID id;
    String name;
    String type;
    String location;
    UUID userId;
    Double energyConsumed;
}
