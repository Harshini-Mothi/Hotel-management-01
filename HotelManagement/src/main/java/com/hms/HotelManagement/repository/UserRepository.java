package com.hms.HotelManagement.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hms.HotelManagement.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
}
