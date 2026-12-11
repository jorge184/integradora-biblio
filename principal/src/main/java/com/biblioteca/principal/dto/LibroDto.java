package com.biblioteca.principal.dto;
import com.biblioteca.principal.entity.*;
import java.math.BigDecimal;
public record LibroDto(Long id, String titulo, String isbn, Seccion seccion, AutorResumenDto autor, BigDecimal multaPorDia) {}
