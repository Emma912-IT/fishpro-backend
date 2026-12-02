package com.example.fishpro.dto;

import com.example.fishpro.entity.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private User.Role role;
}