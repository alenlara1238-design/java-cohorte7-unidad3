package com.devsenior.peliculas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.devsenior.peliculas.model.Usuario;
import com.devsenior.peliculas.repository.UsuarioRepository;

@Configuration
public class UserDetailsConfig {

    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository repository) {
        return username -> {
            Usuario usuario = repository.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("usuario no econtrado"));
            return User.withUsername(usuario.getUsername())
                    .password(usuario.getPassword())
                    .authorities(usuario.getRol())
                    .build();
        };
    }

    @Bean 
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
