package com.literalura.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.literalura.service.LivroService;
import com.literalura.model.Livro;

@RestController
@RequestMapping("/livros")
public class LivroController {

 @Autowired
 private LivroService service;

 @GetMapping
 public List<Livro> listar(){

  return service.listar();

 }

}