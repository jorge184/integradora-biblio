package com.biblioteca.principal.dto;
import com.biblioteca.principal.entity.Seccion;
import jakarta.validation.constraints.*;
public record LibroRequest(@NotBlank @Size(max=200) String titulo, @Size(max=20) String isbn, @NotNull Seccion seccion, @NotNull Long autorId) {}
