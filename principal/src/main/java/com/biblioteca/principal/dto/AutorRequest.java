package com.biblioteca.principal.dto;
import jakarta.validation.constraints.*;
public record AutorRequest(@NotBlank @Size(max=150) String nombre, @Size(max=500) String biografia) {}
