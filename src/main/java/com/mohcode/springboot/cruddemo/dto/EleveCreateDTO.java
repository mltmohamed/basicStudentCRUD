package com.mohcode.springboot.cruddemo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record EleveCreateDTO(
    @NotBlank(message = "Le nom est obligatoire")
    String nom,
    @NotBlank(message="l'email est obligatoire")
    @Email(message = "Email invalide")
    String email
){}


