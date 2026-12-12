package com.davak.deviceservice;

import com.davak.deviceservice.entity.Device;
import com.davak.deviceservice.model.DeviceType;
import com.davak.deviceservice.repository.DeviceRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

@Slf4j
@SpringBootTest
class DeviceServiceApplicationTests {

    public static final int NUMBER_OF_DEVICES = 200;
    @Autowired
    private DeviceRepository deviceRepository;

    public static final String[] userIds = {
            "1611be97-7942-4107-a4d7-cc7cc117a919",
            "0bcfca93-eae3-49c4-aa89-c62fdc874fe4",
            "e62d4568-a284-4923-849f-c5034c400d74",
            "9af3eda1-ea07-4803-ad97-fc22da9f46e7",
            "a6bbf22e-5186-4694-ad48-1cd1039c1bac",
            "1ff23433-8ac5-4233-9f56-99507449aaed",
            "c8ae1ab2-0bff-4b50-a5bf-5aeec7ab12f1",
            "fe3817cb-3a32-4598-a5fb-3e90570ca9e6",
            "099652b9-6cea-4126-b126-c945a2d06a9b",
            "bbcb3214-84f6-46fd-bef6-2d0bb67f28aa"
    };

    @Test
    void contextLoads() {
    }

    @Disabled
    @Test
    void createDevices() {
        for (int i = 1; i <= NUMBER_OF_DEVICES; i++) {
            var device = Device.builder()
                    .name("Device " + i)
                    .type(DeviceType.values()[i % DeviceType.values().length])
                    .location("Location " + ((i % 3) + 1))
                    .userId(UUID.fromString(userIds[i % userIds.length]))
                    .build();
            deviceRepository.save(device);
        }
        log.info("Device Repository has been populated");
    }

}
