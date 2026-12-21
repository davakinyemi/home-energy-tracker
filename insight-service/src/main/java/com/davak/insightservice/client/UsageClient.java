package com.davak.insightservice.client;

import com.davak.insightservice.dto.UsageDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
public class UsageClient {

    private final RestClient restClient;

    public UsageClient(RestClient.Builder restClientBuilder,
                        @Value("${usage.service.url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    public UsageDto getXDaysUsageForUser (UUID userId, int days) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/{userId}")
                        .queryParam("days", days)
                        .build(userId))
                .retrieve()
                .body(UsageDto.class);
    }
}
