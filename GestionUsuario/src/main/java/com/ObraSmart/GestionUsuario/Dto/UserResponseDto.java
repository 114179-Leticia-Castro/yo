package com.ObraSmart.GestionUsuario.Dto;


import com.ObraSmart.GestionUsuario.Entity.Role;
import com.ObraSmart.GestionUsuario.Entity.UserStatus;

public record UserResponseDto(
        Long id,
        String username,
        String name,
        String lastName,
        String email,
        String phone,
        Role role,
        UserStatus status
) {}