package com.example.demo.repositories;

import com.example.demo.entities.User;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User,UUID> {

    Optional<User> findByName(String name);
    boolean existsByName(@NonNull String name);

    boolean existsByEmail(String email);
    boolean existsById(UUID id);

}
