package com.example.subseription.controller;

import com.example.subseription.dto.SignInDTO;
import com.example.subseription.dto.SignUpDTO;
import com.example.subseription.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/auth")
public interface AuthController {

    @PostMapping("/signup")
    ResponseEntity<?> signup(@RequestBody SignUpDTO signUpDTO);

    @PostMapping("/signin")
    ResponseEntity<?> signin(@RequestBody SignInDTO signUser, HttpSession session);

    @GetMapping("/all-users")
    ResponseEntity<?> getAllUsers(HttpSession session);
}
