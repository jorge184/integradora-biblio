package com.biblioteca.principal.entity;
import jakarta.persistence.*;
@Entity @Table(name="libros")
public class Libro {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @Column(nullable=false, length=200) private String titulo;
  @Column(length=20) private String isbn;
  @Enumerated(EnumType.STRING) @Column(nullable=false, length=20) private Seccion seccion;
  @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="autor_id", nullable=false) private Autor autor;
  protected Libro() {}
  public Libro(String titulo, String isbn, Seccion seccion, Autor autor){this.titulo=titulo;this.isbn=isbn;this.seccion=seccion;this.autor=autor;}
  public Long getId(){return id;} public String getTitulo(){return titulo;} public String getIsbn(){return isbn;} public Seccion getSeccion(){return seccion;} public Autor getAutor(){return autor;}
  public void setTitulo(String v){titulo=v;} public void setIsbn(String v){isbn=v;} public void setSeccion(Seccion v){seccion=v;} public void setAutor(Autor v){autor=v;}
}
