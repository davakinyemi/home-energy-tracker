package com.davak.userservice.testsupport;

import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.postgresql.PostgreSQLContainer;

public abstract class PostgreSqlTestcontainerBase {

    @ServiceConnection
    @Container
    static PostgreSQLContainer postgreSql = new PostgreSQLContainer("postgres:18")
            .withDatabaseName("home_energy_tracker")
            .withUsername("admin")
            .withPassword("password");
}
