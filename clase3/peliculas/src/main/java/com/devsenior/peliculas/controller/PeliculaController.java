package com.devsenior.peliculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.peliculas.dto.PeliculaRequestDTO;
import com.devsenior.peliculas.dto.PeliculaResponseDTO;
import com.devsenior.peliculas.service.PeliculaService;

@RestController 
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaService service;

    public PeliculaController(PeliculaService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> crear(
        @RequestBody PeliculaRequestDTO request
    ){
        PeliculaResponseDTO respuesta = this.service.crear(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> listar(){
        List<PeliculaResponseDTO>  peliculas = this.service.listar();

        return ResponseEntity.ok(peliculas);
        
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> buscarPorId(@PathVariable Long id){
          PeliculaResponseDTO respuesta =  this.service.buscarPorId(id);
          return ResponseEntity.ok(respuesta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> actualizar(
            @PathVariable Long id, @RequestBody PeliculaRequestDTO request
    ){
        PeliculaResponseDTO respuesta = service.actualizar(id, request);

        return ResponseEntity.ok(respuesta);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        this.service.eliminar(id);

        return ResponseEntity.noContent().build();
    } 

}
