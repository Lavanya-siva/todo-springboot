package com.example.helloWorld.service;

import com.example.helloWorld.repository.UserRepository;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
import com.example.helloWorld.model.*;

@Service
public class UserService {

    @Autowired
    private UserRepository UserRepository;

    public User getByUserId(Long id) {
        return UserRepository.findById(id).orElseThrow( ()-> new RuntimeException("user id not found") );
    }
    public User createUser(User user) {
        return UserRepository.save(user);
    }
}