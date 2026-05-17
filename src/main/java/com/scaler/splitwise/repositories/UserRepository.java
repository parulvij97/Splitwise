package com.scaler.splitwise.repositories;

import com.scaler.splitwise.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findById(long userId);
}
// if interviewer says that do not use jpa repository then make this class instead of
// an interface and use map here like we did when we dont use db in assignments