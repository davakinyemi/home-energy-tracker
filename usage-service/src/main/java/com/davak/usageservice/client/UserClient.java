package com.davak.usageservice.client;

import com.davak.usageservice.dto.DeviceDto;
import com.davak.usageservice.dto.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
public class UserClient {

    private final RestClient restClient;

    public UserClient(RestClient.Builder restClientBuilder,
                        @Value("${user.service.url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    public UserDto getUserById (UUID userId) {
        return restClient.get()
                .uri("/{userId}", userId)
                .retrieve()
                .body(UserDto.class);
    }
}

