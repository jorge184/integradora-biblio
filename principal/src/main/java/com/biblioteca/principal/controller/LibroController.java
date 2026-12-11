package com.biblioteca.principal.controller;

import com.biblioteca.principal.dto.LibroDto;
import com.biblioteca.principal.dto.LibroRequest;
import com.biblioteca.principal.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    @GetMapping
    public List<LibroDto> listar() {
        return service.listarLibros();
    }

    @GetMapping("/{id}")
    public LibroDto obtener(@PathVariable Long id) {
        return service.obtenerLibro(id);
    }

    @PostMapping
    public ResponseEntity<LibroDto> crear(@Valid @RequestBody LibroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearLibro(request));
    }
}
