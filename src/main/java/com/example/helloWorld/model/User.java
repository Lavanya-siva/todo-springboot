package com.example.helloWorld.model;
import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue
    Long id;
    @Email(message = "Invalid email format")
    String email;
    String username;
    @Size(min = 5, message = "Password must be at least 5 characters")
    String password;
    @Builder.Default
    LocalDateTime createdDate = LocalDateTime.now();
    @Builder.Default
    LocalDateTime lastModifiedDate =LocalDateTime.now();
}