package com.devsenior.peliculas.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.peliculas.dto.AuthRequestDTO;
import com.devsenior.peliculas.dto.AuthResponseDTO;
import com.devsenior.peliculas.security.JwtService;

@RestController 
@RequestMapping("/auth")
public class AuthController {
        private final AuthenticationManager authenticationManager;
        private final JwtService jwtService;

        public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService
        ){
            this.authenticationManager = authenticationManager;
            this.jwtService = jwtService;
        }

        @PostMapping("/login")
        public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request){
            // Solicita a Spring SecurityVerificar las credenciales.
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(),
            request.getPassword())
            );

            // Sí la autenticación fue exitosa genera élJWT
            String token = jwtService.generateToken(request.getUsername());

            // Devolvemos el token al cliente
            return ResponseEntity.ok(new AuthResponseDTO(token));

        }





}
