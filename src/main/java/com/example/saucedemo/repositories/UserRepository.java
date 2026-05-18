package com.example.saucedemo.repositories;

import com.example.saucedemo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Used to retrieve a single user record based on their account state (e.g., 'locked')
    Optional<User> findFirstByAccountStatus(String accountStatus);

}