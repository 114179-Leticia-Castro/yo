package com.ObraSmart.GestionUsuario.Dto;


import com.ObraSmart.GestionUsuario.Entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterUserDto(
        String username,
        String password,
        String name,
        String lastName,
        String address,
        String phone,
        String email,
        @NotNull Role role
) {
    @NotBlank
    public String username() { return username; }

    @NotBlank
    public String password() { return password; }

    @NotBlank
    public String name() { return name; }

    @NotBlank
    public String lastName() { return lastName; }

    @NotBlank
    public String address() { return address; }

    @NotBlank
    @Pattern(regexp = "\\d{6,15}", message = "Teléfono inválido")
    public String phone() { return phone; }

    @NotBlank
    @Email(message = "Email inválido")
    public String email() { return email; }
}

