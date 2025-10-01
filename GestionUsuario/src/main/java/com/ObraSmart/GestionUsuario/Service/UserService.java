package com.ObraSmart.GestionUsuario.Service;

import com.ObraSmart.GestionUsuario.Entity.User;
import com.ObraSmart.GestionUsuario.Entity.UserStatus;
import com.ObraSmart.GestionUsuario.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository repo;

    public List<User> listAll() {
        return repo.findAll();
    }

    public Optional<User> findById(Long id) {
        return repo.findById(id);
    }

    public String softDelete(Long id) {
        var u = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
        if (u.getStatus() == UserStatus.INACTIVE) {
            return "El usuario ya se encuentra dado de Baja";
        }
        u.setStatus(UserStatus.INACTIVE);
        repo.save(u);
        return "Usuario dado de baja con éxito";
    }


}