package com.davak.usageservice.controller;

import com.davak.usageservice.dto.UsageDto;
import com.davak.usageservice.service.UsageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/usage")
@RequiredArgsConstructor
public class UsageController {

    private final UsageService usageService;

    @GetMapping("/{userId}")
    public ResponseEntity<UsageDto> getUserDeviceUsage(
            @PathVariable UUID userId,
            @RequestParam(defaultValue = "3") int days
    ) {
        final UsageDto usage = usageService.getXDaysForUsageForUser(userId, days);
        return ResponseEntity.ok(usage);
    }

}
