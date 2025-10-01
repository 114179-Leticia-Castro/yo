package com.ObraSmart.GestionUsuario.Service;


import com.ObraSmart.GestionUsuario.Repository.UserRepository;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.Collections;

import com.ObraSmart.GestionUsuario.Entity.User;

@Service
public class UserDetailsServiceImpl implements UserDetailsService, org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User u = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        if (u.getStatus() != null && u.getStatus().name().equals("INACTIVE")) {
            throw new DisabledException("Usuario inactivo");
        }
        var authority = new SimpleGrantedAuthority(u.getRole().name());
        return new org.springframework.security.core.userdetails.User(
                u.getUsername(),
                u.getPassword(),
                Collections.singletonList(authority)
        );
    }
}