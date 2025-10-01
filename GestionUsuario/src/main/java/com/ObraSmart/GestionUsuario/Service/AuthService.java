package com.ObraSmart.GestionUsuario.Service;


import com.ObraSmart.GestionUsuario.Config.JwtService;
import com.ObraSmart.GestionUsuario.Dto.AuthResponseDto;
import com.ObraSmart.GestionUsuario.Dto.LoginRequestDto;
import com.ObraSmart.GestionUsuario.Dto.RegisterUserDto;
import com.ObraSmart.GestionUsuario.Entity.User;
import com.ObraSmart.GestionUsuario.Entity.UserStatus;
import com.ObraSmart.GestionUsuario.Repository.UserRepository;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtService jwtService;
    @Autowired
    private AuthenticationManager authenticationManager;

    public String register(RegisterUserDto dto, String creatorUsername) {
        if (repo.existsByUsername(dto.username())) {
            throw new IllegalArgumentException("El usuario ya existe");
        }
        if (repo.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Ya existe un Usuario con ese Email");
        }
        User u = User.builder()
                .username(dto.username())
                .password(passwordEncoder.encode(dto.password()))
                .firstname(dto.name())
                .lastName(dto.lastName())
                .address(dto.address())
                .phone(dto.phone())
                .email(dto.email())
                .role(dto.role())
                .status(UserStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .createdBy(creatorUsername == null ? "system" : creatorUsername)
                .build();
        repo.save(u);
        return "Usuario creado con éxito";
    }

    public AuthResponseDto authenticate(LoginRequestDto dto) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.username(), dto.password())
            );
        } catch (BadCredentialsException e) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos");
        } catch (DisabledException de) {
            throw new IllegalStateException("Usuario inactivo, contacte al administrador");
        }

        // Si llegó hasta acá, autenticación exitosa
        String token = jwtService.generateToken(dto.username());
        return new AuthResponseDto(token);
    }
}