package com.devsenior.peliculas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;


import com.devsenior.peliculas.repository.UsuarioRepository;

@Configuration 
public class UserDetailsConfig {

    @Bean
    public UserDetailsService userDetailsService(UsuarioRepository repository){
        return username -> {
            Usuario usuario = repository.findByUserName(username)
                                    .orElseThrow(()-> new UserNameNotFoundException("usuario no econtrado"));
            return User.withUsername(usuario.getUsername())
                    .password(usuario.getPassword())
                    .authorities(usuario.getRol())
                    .build();
        };
    }
}
