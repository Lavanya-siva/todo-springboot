package com.example.helloWorld.model;
import jakarta.validation.constraints.*;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
public class Task {
    @Id
    @GeneratedValue
    Long id;
    @NotBlank(message="Title should not be blank")
    @Size(min = 7, max = 100, message = "Title must be between 7 and 100 characters")
    String title;
    String description;
    @NotNull(message = "Completion status must be specified")
    Boolean isComplete;
    private LocalDate dueDate;
}