package com.biblioteca.principal.service;

import com.biblioteca.principal.dto.AutorResumenDto;
import com.biblioteca.principal.dto.LibroDto;
import com.biblioteca.principal.dto.LibroRequest;
import com.biblioteca.principal.entity.Autor;
import com.biblioteca.principal.entity.Libro;
import com.biblioteca.principal.exception.RecursoNoEncontradoException;
import com.biblioteca.principal.repository.AutorRepository;
import com.biblioteca.principal.repository.LibroRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class LibroService {

    private final AutorRepository autores;
    private final LibroRepository libros;
    private final MultaService multas;

    public LibroService(AutorRepository autores, LibroRepository libros, MultaService multas) {
        this.autores = autores;
        this.libros = libros;
        this.multas = multas;
    }

    public List<LibroDto> listarLibros() {
        return libros.findAllByOrderByIdAsc().stream().map(this::convertir).toList();
    }

    public LibroDto obtenerLibro(Long id) {
        Libro libro = libros.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado"));
        return convertir(libro);
    }

    public List<LibroDto> listarPorAutor(Long autorId) {
        if (!autores.existsById(autorId)) {
            throw new RecursoNoEncontradoException("Autor no encontrado");
        }
        return libros.findByAutor_IdOrderByIdAsc(autorId).stream().map(this::convertir).toList();
    }

    @Transactional
    public LibroDto crearLibro(LibroRequest request) {
        Autor autor = autores.findById(request.autorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Autor no encontrado"));
        Libro libro = new Libro(
                request.titulo().trim(),
                request.isbn(),
                request.seccion(),
                autor);
        return convertir(libros.save(libro));
    }

    private LibroDto convertir(Libro libro) {
        AutorResumenDto autor = new AutorResumenDto(libro.getAutor().getId(), libro.getAutor().getNombre());
        return new LibroDto(
                libro.getId(),
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getSeccion(),
                autor,
                multas.multaPorDia(libro.getSeccion()));
    }
}
