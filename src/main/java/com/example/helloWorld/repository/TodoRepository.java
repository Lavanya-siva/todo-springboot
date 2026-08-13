package com.example.helloWorld.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.helloWorld.model.*;


@Repository
public interface TodoRepository extends JpaRepository<Task,Long> {

}