package com.example.subseription.service.impl;

import com.example.subseription.dto.SignInDTO;
import com.example.subseription.dto.SignUpDTO;
import com.example.subseription.entity.User;
import com.example.subseription.message.ResponseMessage;
import com.example.subseription.repository.UserRepository;
import com.example.subseription.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service("authService")
public class AuthServiceImpl implements AuthService {
    private final UserRepository  userRepository;

    @Override
    public ResponseMessage signUp(SignUpDTO userDTO) {
        Optional<User> byUsername = userRepository.findByUsername(userDTO.getUsername());
        if(byUsername.isPresent()){
          return  ResponseMessage.builder().message("Username is existed").success(false).data(userDTO).build();

        }
        User user  = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setBalance(userDTO.getBalance());
        user.setProfileStatus(userDTO.getProfileStatus());
        user.setRole(userDTO.getRole());
        userRepository.save(user);

        return ResponseMessage.builder().success(true).message("User created successfully").data(user).build();
    }

    @Override
    public ResponseMessage signIn(SignInDTO signInDTO, HttpSession session) {
        Optional<User> byUsername = userRepository.findByUsername(signInDTO.getUsername());

        if(byUsername.isEmpty()){
            return ResponseMessage.builder().success(false).message("User not found").data(signInDTO).build();
        }

        if(!byUsername.get().getPassword().equals(signInDTO.getPassword())){
            return ResponseMessage.builder().success(false).message("Wrong password").data(signInDTO).build();
        }

        session.setAttribute("currentUser",byUsername.get());

        return ResponseMessage.builder().success(true).message("Successfully logged in").data(signInDTO).build();

    }

    @Override
    public ResponseMessage getAllUsers(HttpSession session) {
        List<User> all = userRepository.findAll();
        if(all.isEmpty()){
            return ResponseMessage.builder().success(false).message("No users found").data(null).build();
        }
        return ResponseMessage.builder().success(true).message("All users").data(all).build();
    }


}
