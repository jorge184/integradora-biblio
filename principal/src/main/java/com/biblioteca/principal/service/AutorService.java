package com.biblioteca.principal.service;

import com.biblioteca.principal.dto.AutorDto;
import com.biblioteca.principal.dto.AutorRequest;
import com.biblioteca.principal.dto.LibroDto;
import com.biblioteca.principal.entity.Autor;
import com.biblioteca.principal.repository.AutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AutorService {

    private final AutorRepository autores;
    private final LibroService libros;

    public AutorService(AutorRepository autores, LibroService libros) {
        this.autores = autores;
        this.libros = libros;
    }

    public List<AutorDto> listarAutores() {
        return autores.findAll().stream()
                .map(autor -> new AutorDto(
                        autor.getId(),
                        autor.getNombre(),
                        autor.getBiografia(),
                        libros.listarPorAutor(autor.getId())))
                .toList();
    }

    public List<LibroDto> librosDeAutor(Long autorId) {
        return libros.listarPorAutor(autorId);
    }

    @Transactional
    public AutorDto crearAutor(AutorRequest request) {
        Autor autor = autores.save(new Autor(request.nombre().trim(), request.biografia()));
        return new AutorDto(autor.getId(), autor.getNombre(), autor.getBiografia(), List.of());
    }
}
