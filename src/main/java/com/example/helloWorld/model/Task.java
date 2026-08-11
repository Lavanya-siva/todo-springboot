package com.example.helloWorld.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Data
public class Task {
    @Id
    @GeneratedValue
    Long id;
    String title;
    String description;
    Boolean isComplete;
}