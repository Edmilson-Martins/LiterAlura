package com.literalura.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Autor {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String nome;
 private Integer nascimento;
 private Integer falecimento;

 @OneToMany(mappedBy = "autor")
 private List<Livro> livros;

}