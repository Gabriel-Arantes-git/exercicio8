package com.exercicios.exercicio8.controller;

import com.exercicios.exercicio8.entity.Departamento;
import com.exercicios.exercicio8.service.DepartamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departamentos")
public class DepartamentoEndpoint {

    private final DepartamentoService departamentoService;

    public DepartamentoEndpoint(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public ResponseEntity<List<Departamento>> getLivros(){
        return ResponseEntity.ok().body(departamentoService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departamento> getLivroById(@PathVariable Long id){
        return ResponseEntity.ok().body(departamentoService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Departamento> createLivro(@RequestBody Departamento livro){
        return ResponseEntity.status(201).body(departamentoService.save(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivroById(@PathVariable Long id){
        departamentoService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
