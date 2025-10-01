package com.ObraSmart.GestionUsuario.Controller;

import com.ObraSmart.GestionUsuario.Dto.AuthResponseDto;
import com.ObraSmart.GestionUsuario.Dto.LoginRequestDto;
import com.ObraSmart.GestionUsuario.Dto.RegisterUserDto;
import com.ObraSmart.GestionUsuario.Service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody @Valid LoginRequestDto req) {
        var res = authService.authenticate(req);
        return ResponseEntity.ok(res);
    }

    // Only ADMIN can call this endpoint (configured in SecurityConfig)
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterUserDto dto, Authentication auth) {
        String creator = (auth == null) ? "system" : auth.getName();
        var msg = authService.register(dto, creator);
        return ResponseEntity.ok(msg);
    }
}
