package com.devsenior.peliculas.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component 
public class JwtAuthenticationFilter extends OncePerRequestFilter{
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
        JwtService jwtService,
        UserDetailsService userDetailsService
    ){
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }


    
    protected void doFilterInternal( 
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain) throws IOException, ServletException{
       // Obtiene el encabezado autorization de la solicitud.
       String authHeader = request.getHeader("Authorization");

       // Si no existe un token  Bearer Continúa con el siguiente filtro.
       if(authHeader == null || !authHeader.startsWith("Bearer ")){
        filterChain.doFilter(request, response);
        return;
       }

       // Extrae el token eliminando el prefijo  Bearer
       String token = authHeader.substring(7);


       String username = jwtService.extractUsername(token);

       // Comprueba que todavía no exista una autenticación en el contexto.
       if(username != null 
            && SecurityContextHolder.getContext().getAuthentication() == null
       ){
            //Busca los datos del usuario en postgreSQL
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);

            // Comprueba la validez del token
            if(jwtService.isTokenValid(token, userDetails.getUsername())){
                // Construye el objeto de autenticación con los roles del usuario
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    userDetails,
                    null,
                    userDetails.getAuthorities()
                );

                // Agrega información de la solicitud al objeto de autenticación.
                authentication.setDetails(
                    new WebAuthenticationDetailsSource()
                            .buildDetails(request)
                );

                // Registra el usuario autenticado en Spring Security.
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
       }

       // Permite que la solicitud continúe por la cadena de filtros
       filterChain.doFilter(request, response);

    }



}
