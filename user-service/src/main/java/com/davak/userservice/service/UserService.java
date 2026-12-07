package com.davak.userservice.service;

import com.davak.userservice.dto.UserDto;
import com.davak.userservice.entity.User;
import com.davak.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author Dave AKN
 * @version 1.0
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto createUser(UserDto input) {
        // Simulate user creation logic
        // Don't log the whole DTO: it holds personal data (email, address)
        // and raw client strings, which could forge extra log lines.
        log.info("Creating user");
        final User createdUser = User.builder()
                .name(input.getName())
                .surname(input.getSurname())
                .email(input.getEmail())
                .address(input.getAddress())
                .alert(input.isAlert())
                .energyAlertThreshold(input.getEnergyAlertThreshold())
                .build();

        final User savedUser = userRepository.save(createdUser);

        return toDto(savedUser);
    }

    public UserDto getUserById(UUID id) {
        log.info("Getting user by id {}", id);
        return userRepository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }

    public void updateUser(UUID id, UserDto userDto) {
        log.info("Updating user with id {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());
        user.setAlert(userDto.isAlert());
        user.setEnergyAlertThreshold(userDto.getEnergyAlertThreshold());

        userRepository.save(user);
    }

    public void deleteUser(UUID id) {
        log.info("Deleting user with id {}", id);
        User user =  userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        userRepository.delete(user);
    }

    private UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .email(user.getEmail())
                .address(user.getAddress())
                .alert(user.isAlert())
                .energyAlertThreshold(user.getEnergyAlertThreshold())
                .build();
    }
}
