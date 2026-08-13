package com.example.helloWorld.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.helloWorld.model.*;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {
//Optional<User> findByUsername(String username);
Optional<User> findByEmail(String email);
}