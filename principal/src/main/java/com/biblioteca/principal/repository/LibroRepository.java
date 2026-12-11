package com.biblioteca.principal.repository;
import com.biblioteca.principal.entity.Libro;
import org.springframework.data.jpa.repository.*;
import java.util.List;
public interface LibroRepository extends JpaRepository<Libro,Long> {
 @EntityGraph(attributePaths="autor") List<Libro> findAllByOrderByIdAsc();
 @EntityGraph(attributePaths="autor") List<Libro> findByAutor_IdOrderByIdAsc(Long autorId);
}
