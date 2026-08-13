package com.example.helloWorld.controller;

import com.example.helloWorld.JwtUtil;
import com.example.helloWorld.repository.UserRepository;
import com.example.helloWorld.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.helloWorld.model.User;
import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register( @RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        if(userRepository.findByEmail(email).isPresent()){
            return new ResponseEntity<>(Map.of("error", "User already Exists"), HttpStatus.BAD_REQUEST);
        }
        String hashedPassword = passwordEncoder.encode(password);

        userService.createUser(User.builder().email(email).password(hashedPassword).build());
        return new ResponseEntity<>(Map.of("Success", "User Created"), HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login( @RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");
        var userOptional=userRepository.findByEmail(email);

        if(userOptional.isEmpty()){
            return new ResponseEntity<>(Map.of("error", "User not found"), HttpStatus.BAD_REQUEST);
        }

        User user=userOptional.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            return new ResponseEntity<>(Map.of("error", "Invalid credentials"), HttpStatus.UNAUTHORIZED);
        }

        String token = jwtUtil.generateToken(email);
        return new ResponseEntity<>(Map.of("accessToken", token), HttpStatus.OK);
    }

}
