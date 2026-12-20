package com.davak.deviceservice.dto;

import com.davak.deviceservice.model.DeviceType;
import lombok.Builder;

import java.util.UUID;

@Builder
public record DeviceDto (
        UUID id,
        String name,
        DeviceType type,
        String location,
        UUID userId) {}
