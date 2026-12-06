package com.davak.userservice.repository;

import com.davak.userservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author Dave AKN
 * @version 1.0
 */
public interface UserRepository extends JpaRepository<User, UUID> {

}
