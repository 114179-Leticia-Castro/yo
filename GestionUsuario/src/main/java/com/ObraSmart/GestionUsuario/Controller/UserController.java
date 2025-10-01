package com.ObraSmart.GestionUsuario.Controller;


import com.ObraSmart.GestionUsuario.Dto.UserResponseDto;
import com.ObraSmart.GestionUsuario.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> listUsers() {
        var users = userService.listAll();
        // map to UserResponseDto (sin password)
        var dtos = users.stream()
                .map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getFirstname(), u.getLastName(), u.getEmail(), u.getPhone(), u.getRole(), u.getStatus()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        String msg = userService.softDelete(id);
        return ResponseEntity.ok(msg);
    }

    // PUT /users/{id} update and POST /users/recover-password to implement similarly
}