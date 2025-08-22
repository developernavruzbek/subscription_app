package com.example.subseription.entity;

import com.example.subseription.entity.enums.ProfileStatus;
import com.example.subseription.entity.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@Table(name = "users")
public class User extends AbsEntity{

  private String username;
  private String password;
  private Double balance;
  @Enumerated(EnumType.STRING)
  private ProfileStatus  profileStatus;

  @Enumerated(EnumType.STRING)
  private Role role;

}
