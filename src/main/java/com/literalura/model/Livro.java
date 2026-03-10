package com.literalura.model;

import jakarta.persistence.*;

@Entity
public class Livro {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String titulo;
 private String idioma;
 private Integer downloads;

 @ManyToOne
 private Autor autor;

}