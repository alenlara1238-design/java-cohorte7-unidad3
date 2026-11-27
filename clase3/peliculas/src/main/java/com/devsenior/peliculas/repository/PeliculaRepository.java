package com.devsenior.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsenior.peliculas.model.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long>{

}
