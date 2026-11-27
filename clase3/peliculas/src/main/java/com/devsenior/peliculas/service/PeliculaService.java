package com.devsenior.peliculas.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.stereotype.Service;

import com.devsenior.peliculas.dto.PeliculaRequestDTO;
import com.devsenior.peliculas.dto.PeliculaResponseDTO;
import com.devsenior.peliculas.model.Pelicula;
import com.devsenior.peliculas.repository.PeliculaRepository;

@Service 
public class PeliculaService {

    private final PeliculaRepository repository;

    public PeliculaService(PeliculaRepository repository){
        this.repository = repository;
    }

    public PeliculaResponseDTO crear(PeliculaRequestDTO request){
        Pelicula pelicula = new Pelicula(
            request.getTitulo(),
            request.getDirector(),
            request.getAnio(),
            request.getGenero(),
            request.getDuration()
        );

        Pelicula peliculaGuardada = repository.save(pelicula);

        return convertirAResponse(peliculaGuardada);
    }


    public List<PeliculaResponseDTO> listar(){
        return repository.findAll()
                .stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public PeliculaResponseDTO buscarPorId(Long id){
           Pelicula pelicula = this.repository.findById(id)
                                .orElseThrow(()-> new RuntimeException("Pelicula no encontrada"));

            return convertirAResponse(pelicula);
    }

    public PeliculaResponseDTO actualizar(Long id, PeliculaRequestDTO request){
        Pelicula pelicula = this.repository.findById(id)
        .orElseThrow(()-> new RuntimeException("Pelicula no encontrada"));

        pelicula.setTitulo(request.getTitulo());
        pelicula.setDirector(request.getDirector());
        pelicula.setAnio(request.getAnio());
        pelicula.setGenero(request.getGenero());
        pelicula.setDuration(request.getDuration());

        Pelicula peliculaActualzada = this.repository.save(pelicula);

        return convertirAResponse(peliculaActualzada);
    }

    public void eliminar(Long id){
        if(!this.repository.existsById(id)){
            throw new RuntimeException("la pelicula no existe");
        }

        this.repository.deleteById(id);

    }

    private PeliculaResponseDTO convertirAResponse(Pelicula pelicula){
        return new PeliculaResponseDTO(
            pelicula.getId(),
            pelicula.getTitulo(),
            pelicula.getDirector(),
            pelicula.getAnio(),
            pelicula.getGenero(),
            pelicula.getDuration()
        );
    }

    







}
