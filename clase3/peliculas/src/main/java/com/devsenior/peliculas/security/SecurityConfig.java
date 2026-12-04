package com.devsenior.peliculas.security;

import java.beans.BeanProperty;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import io.jsonwebtoken.Jwt;

import org.springframework.security.config.Customizer;

@Configuration 
public class SecurityConfig {

    // Este  método expone El authentication manager para utilizarlo en Auth Controller
    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration configuration
    )throws Exception{
        return configuration.getAuthenticationManager();
    }

    //Define las reglas de seguridad de nuestra API.
    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
        JwtAuthenticationFilter jwtAuthenticationFilter
    )throws Exception{
        http    
            // Deshabilita CSRF porque trabajamos con una API rest sin sesiones
            .csrf(csrf -> csrf.disable())

            // Deshabilita el formulario de login predeterminado
            .formLogin(form -> form.disable())

            // Deshabilita la autenticación HTTP Basic 
            .httpBasic(basic -> basic.disable())

            //Evita que spring Mantenga sesiones de usuario.
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            //Define qué solicitudes están permitidas y cuáles requieren roles 
            .authorizeHttpRequests(auth -> auth

                //El inicio de sesión debe estar disponible para todos.
                .requestMatchers("/auth/login").permitAll()

                //USER  y ADMIN Pueden consultar películas
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/peliculas",
                    "/api/peliculas/**"
                ).hasAnyRole("USER", "ADMIN")

                //USER  y ADMIN Pueden crear películas
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/peliculas"
                ).hasAnyRole("USER", "ADMIN")


                // Solamente ADMIN puede actualizar peliculas
                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/peliculas/**"
                ).hasRole("ADMIN")

                // Solamente ADMIN Puede eliminar películas
                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/peliculas"
                ).hasRole("ADMIN")

                // Cualquier otra solicitud requiere autenticación.
                .anyRequest().authenticated()

            )

            //Incorpora nuestro filtro JWT a la cadena de seguridad.
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

            return http.build();
    }
}
