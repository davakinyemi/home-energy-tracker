package com.davak.userservice.integration;

import com.davak.userservice.dto.UserDto;
import com.davak.userservice.entity.User;
import com.davak.userservice.repository.UserRepository;
import com.davak.userservice.testsupport.PostgreSqlTestcontainerBase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Testcontainers(disabledWithoutDocker = true)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@AutoConfigureRestTestClient
@ActiveProfiles("test")
public class UserServiceIntegrationTest extends PostgreSqlTestcontainerBase {

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private UserRepository  userRepository;

    @Test
    void createUser_viaRestApi_persistsAndReturnsUser() {
        UserDto request = UserDto.builder()
                .name("Dave")
                .surname("Ak")
                .email("davak@email.com")
                .address("1223 St")
                .alert(true)
                .energyAlertThreshold(2000.0)
                .build();

        UserDto response = restTestClient.post()
                .uri("/api/v1/user")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UserDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(response).isNotNull();
        assertThat(response.id()).isNotNull();
        assertThat(response.name()).isEqualTo("Dave");
        assertThat(response.surname()).isEqualTo("Ak");
        assertThat(response.address()).isEqualTo("1223 St");
        assertThat(response.email()).isEqualTo("davak@email.com");
        assertThat(response.alert()).isTrue();
        assertThat(response.energyAlertThreshold()).isEqualTo(2000.0);

        UserDto loaded = restTestClient.get()
                .uri("/api/v1/user/{id}", response.id())
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(loaded).isNotNull();
        assertThat(loaded.email()).isEqualTo("davak@email.com");
    }

    @Test
    void saveUser_viaRepository_roundTripsThroughMysql() {
        User saved = userRepository.save(User.builder()
                .name("Grace")
                .surname("Hopper")
                .email("grace.it@example.com")
                .address("2 Compiler Way")
                .alert(false)
                .energyAlertThreshold(900.0)
                .build());

        assertThat(saved.getId()).isNotNull();

        User fromDb = userRepository.findById(saved.getId()).orElseThrow();
        assertThat(fromDb.getEmail()).isEqualTo("grace.it@example.com");
        assertThat(fromDb.getName()).isEqualTo("Grace");
        assertThat(fromDb.isAlert()).isFalse();
        assertThat(fromDb.getEnergyAlertThreshold()).isEqualTo(900.0);
    }


    @Test
    void updateUser_viaRestApi_persistsChanges() {
        UserDto createRequest = UserDto.builder()
                .name("Alan")
                .surname("Turing")
                .email("alan.update.it@example.com")
                .address("10 Bletchley Park")
                .alert(true)
                .energyAlertThreshold(500.0)
                .build();

        UserDto created = restTestClient.post()
                .uri("/api/v1/user")
                .contentType(MediaType.APPLICATION_JSON)
                .body(createRequest)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UserDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(created).isNotNull();
        UUID id = created.id();

        UserDto updateRequest = UserDto.builder()
                .id(id)
                .name("Alan Matheson")
                .surname("Turing")
                .email("alan.update.it@example.com")
                .address("12 Wilmslow Rd")
                .alert(false)
                .energyAlertThreshold(750.0)
                .build();

        restTestClient.put()
                .uri("/api/v1/user/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(updateRequest)
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class)
                .isEqualTo("User updated successfully");

        UserDto loaded = restTestClient.get()
                .uri("/api/v1/user/{id}", id)
                .exchange()
                .expectStatus().isOk()
                .expectBody(UserDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(loaded).isNotNull();
        assertThat(loaded.name()).isEqualTo("Alan Matheson");
        assertThat(loaded.address()).isEqualTo("12 Wilmslow Rd");
        assertThat(loaded.alert()).isFalse();
        assertThat(loaded.energyAlertThreshold()).isEqualTo(750.0);
    }

    @Test
    void deleteUser_viaRestApi_removesUser() {
        UserDto createRequest = UserDto.builder()
                .name("Edger")
                .surname("Dijkstra")
                .email("edsger.delete.it@example.com")
                .address("3 Structured Programming Ln")
                .alert(false)
                .energyAlertThreshold(300.0)
                .build();

        UserDto created = restTestClient.post()
                .uri("/api/v1/user")
                .contentType(MediaType.APPLICATION_JSON)
                .body(createRequest)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(UserDto.class)
                .returnResult()
                .getResponseBody();

        assertThat(created).isNotNull();
        UUID id = created.id();

        restTestClient.delete()
                .uri("/api/v1/user/{id}", id)
                .exchange()
                .expectStatus().isNoContent();

        restTestClient.get()
                .uri("/api/v1/user/{id}", id)
                .exchange()
                .expectStatus().isNotFound();
    }
}
