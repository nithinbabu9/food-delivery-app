package com.example.fooddelivery;

import com.example.fooddelivery.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Make sure this returns Optional<User>
    Optional<User> findByEmail(String email);
}
