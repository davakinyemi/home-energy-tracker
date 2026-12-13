package com.davak.deviceservice.dto;

import com.davak.deviceservice.model.DeviceType;

import java.util.UUID;

public record DeviceDto (
        UUID id,
        String name,
        DeviceType type,
        String location,
        UUID userId) {}
