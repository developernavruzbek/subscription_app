package com.example.subseription.controller.impl;

import com.example.subseription.controller.AuthController;
import com.example.subseription.dto.SignInDTO;
import com.example.subseription.dto.SignUpDTO;
import com.example.subseription.entity.User;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {
    private final AuthService authService;
    @Override
    public ResponseEntity<?> signup(SignUpDTO signUpDTO) {
        ResponseMessage responseMessage = authService.signUp(signUpDTO);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> signin(SignInDTO signUser, HttpSession session) {
        ResponseMessage responseMessage = authService.signIn(signUser, session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }

    @Override
    public ResponseEntity<?> getAllUsers(HttpSession session) {
        ResponseMessage responseMessage = authService.getAllUsers(session);
        return ResponseEntity.status(responseMessage.getSuccess()?200:400).body(responseMessage);
    }
}
