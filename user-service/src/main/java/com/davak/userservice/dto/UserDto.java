package com.davak.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import java.util.UUID;

/**
 * @author Dave AKN
 * @version 1.0
 */
@Builder
public record UserDto (
        UUID id,

        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @Size(max = 100)
        String surname,

        @NotBlank
        @Email
        @Size(max = 254)
        String email,

        @Size(max = 255)
        String address,

        boolean alert,

        @PositiveOrZero
        double energyAlertThreshold) {}
