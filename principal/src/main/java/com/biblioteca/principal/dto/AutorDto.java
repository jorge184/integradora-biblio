package com.biblioteca.principal.dto;
import java.util.List;
public record AutorDto(Long id, String nombre, String biografia, List<LibroDto> libros) {}
