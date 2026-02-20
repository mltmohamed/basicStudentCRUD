package com.mohcode.springboot.cruddemo.dto;

import jakarta.validation.constraints.Email;

public record EleveUpdateDTO(
    int id,
    String nom,
    @Email(message = "email invalide")
    String email
){}