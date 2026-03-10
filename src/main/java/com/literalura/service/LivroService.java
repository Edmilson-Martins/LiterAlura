package com.literalura.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.literalura.model.Livro;
import com.literalura.repository.LivroRepository;

@Service
public class LivroService {

 @Autowired
 private LivroRepository repository;

 public List<Livro> listar(){

  return repository.findAll();

 }

}