package com.davak.userservice;

import com.davak.userservice.entity.User;
import com.davak.userservice.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
@Disabled
class UserServiceApplicationTests {

    private static final int NUMBER_OF_USERS = 10;

    @Autowired
    private UserRepository userRepository;
    
    @Test
    void contextLoads() {
    }

    @Disabled
    @Test
    void addUsersToDB() {
        for (int i = 1; i <= NUMBER_OF_USERS; i++) {
            User user = User.builder()
                    .name("User " + i)
                    .surname("Surname " + i)
                    .email("user"+ i + "@example.com")
                    .address(i + " Example St")
                    .alert(i % 2 == 0)
                    .energyAlertThreshold(1000.0 + i)
                    .build();
            userRepository.save(user);
        }

        log.info("User Repository populated successfully");
    }

}
