package com.devsenior.peliculas.dto;

public class PeliculaRequestDTO {
    private String titulo;
    private String director;
    private Integer anio;
    private String genero;
    private Integer duration;

    public PeliculaRequestDTO(){}

    public PeliculaRequestDTO(String titulo, String director, Integer anio, String genero, Integer duration) {
        this.titulo = titulo;
        this.director = director;
        this.anio = anio;
        this.genero = genero;
        this.duration = duration;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    
}
