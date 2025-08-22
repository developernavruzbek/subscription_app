package com.example.subseription.dto;

import com.example.subseription.entity.enums.ProfileStatus;
import com.example.subseription.entity.enums.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

@Data
public class SignUpDTO {
    private String username;
    private String password;
    private Double balance;
    @Enumerated(EnumType.STRING)
    private ProfileStatus profileStatus;

    @Enumerated(EnumType.STRING)
    private Role role;
}
