package com.ObraSmart.GestionUsuario.Config;

import com.ObraSmart.GestionUsuario.Entity.Role;
import com.ObraSmart.GestionUsuario.Entity.User;
import com.ObraSmart.GestionUsuario.Entity.UserStatus;
import com.ObraSmart.GestionUsuario.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
//crea un admin si no existe

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository repo;
    @Autowired
    private PasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {
        if (!repo.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .password(encoder.encode("Admin123!"))
                    .firstname("Admin")
                    .lastName("System")
                    .address("Oficina")
                    .phone("0000000000")
                    .email("admin@obrasmart.local")
                    .role(Role.ADMIN)
                    .status(UserStatus.ACTIVE)
                    .createdAt(LocalDateTime.now())
                    .createdBy("system")
                    .build();
            repo.save(admin);
            System.out.println("Admin creado: admin / Admin123!");
        }
    }
}

//(Una vez creado el admin, podés registrar otros usuarios vía /auth/register usando el token del admin.)