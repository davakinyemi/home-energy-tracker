package com.davak.userservice.service;

import com.davak.userservice.dto.UserDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Dave AKN
 * @version 1.0
 */
@Service
@Slf4j
public class UserService {

    public UserDto createUser(UserDto userDto) {
        // Simulate user creation logic
        // Don't log the whole DTO: it holds personal data (email, address)
        // and raw client strings, which could forge extra log lines.
        log.info("Creating user");
        return userDto;
    }
}
