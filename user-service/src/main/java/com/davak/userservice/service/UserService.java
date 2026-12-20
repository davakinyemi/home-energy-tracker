package com.davak.userservice.service;

import com.davak.userservice.dto.UserDto;
import com.davak.userservice.entity.User;
import com.davak.userservice.exception.UserNotFoundException;
import com.davak.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * @author Dave AKN
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDto createUser(UserDto input) {
        // Simulate user creation logic
        // Don't log the whole DTO: it holds personal data (email, address)
        // and raw client strings, which could forge extra log lines.

        final User createdUser = User.builder()
                .name(input.name())
                .surname(input.surname())
                .email(input.email())
                .address(input.address())
                .alert(input.alert())
                .energyAlertThreshold(input.energyAlertThreshold())
                .build();

        final User savedUser = userRepository.save(createdUser);

        return toDto(savedUser);
    }

    public UserDto getUserById(UUID id) {
        return userRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));
    }

    public List<UserDto> getAllUsers() {
        List<User> devices = userRepository.findAll();
        return devices.stream().map(this::toDto).toList();
    }

    public void updateUser(UUID id, UserDto userDto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));

        user.setName(userDto.name());
        user.setSurname(userDto.surname());
        user.setEmail(userDto.email());
        user.setAddress(userDto.address());
        user.setAlert(userDto.alert());
        user.setEnergyAlertThreshold(userDto.energyAlertThreshold());

        userRepository.save(user);
    }

    public void deleteUser(UUID id) {
        User user =  userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));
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
