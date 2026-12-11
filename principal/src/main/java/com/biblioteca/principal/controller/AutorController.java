package com.biblioteca.principal.controller;

import com.biblioteca.principal.dto.AutorDto;
import com.biblioteca.principal.dto.AutorRequest;
import com.biblioteca.principal.dto.LibroDto;
import com.biblioteca.principal.service.AutorService;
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
@RequestMapping("/api/autores")
public class AutorController {

    private final AutorService service;

    public AutorController(AutorService service) {
        this.service = service;
    }

    @GetMapping
    public List<AutorDto> listar() {
        return service.listarAutores();
    }

    @GetMapping("/{id}/libros")
    public List<LibroDto> libros(@PathVariable Long id) {
        return service.librosDeAutor(id);
    }

    @PostMapping
    public ResponseEntity<AutorDto> crear(@Valid @RequestBody AutorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crearAutor(request));
    }
}
