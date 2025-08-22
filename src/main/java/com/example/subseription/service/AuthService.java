package com.example.subseription.service;

import com.example.subseription.dto.SignInDTO;
import com.example.subseription.dto.SignUpDTO;
import com.example.subseription.entity.User;
import com.example.subseription.message.ResponseMessage;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public interface AuthService {

    ResponseMessage signUp(SignUpDTO user);

    ResponseMessage signIn(SignInDTO signInDTO, HttpSession session);

    ResponseMessage getAllUsers(HttpSession session);
}
