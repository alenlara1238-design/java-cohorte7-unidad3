package com.devsenior.peliculas.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.devsenior.peliculas.model.Usuario;
import com.devsenior.peliculas.repository.UsuarioRepository;

@Configuration 
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(
        UsuarioRepository usuarioRepository,
        PasswordEncoder passwordEncoder
    ){
        return args -> {
            //Crea el administrador solamente si todavía no existe.
            if(usuarioRepository.findByUsername("admin").isEmpty()){
                Usuario admin = new Usuario(
                    "admin",
                    passwordEncoder.encode("admin123"),
                    "ROLE_ADMIN"
                );
                usuarioRepository.save(admin);
            }
            //Crea el usuario normal solamente si todavía no existe.
            if(usuarioRepository.findByUsername("usuario").isEmpty()){
                Usuario usuario = new Usuario(
                    "usuario",
                    passwordEncoder.encode("User123"),
                    "ROLE_USER"
                );
                usuarioRepository.save(usuario);
            }
        };
    }

}
