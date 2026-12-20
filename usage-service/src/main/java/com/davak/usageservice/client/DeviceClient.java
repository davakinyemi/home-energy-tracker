package com.davak.usageservice.client;

import com.davak.usageservice.dto.DeviceDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
public class DeviceClient {

    private final RestClient restClient;

    public DeviceClient(RestClient.Builder restClientBuilder,
                        @Value("${device.service.url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    public DeviceDto getDeviceById (UUID deviceId) {
        return restClient.get()
                .uri("/{deviceId}", deviceId)
                .retrieve()
                .body(DeviceDto.class);
    }
}
