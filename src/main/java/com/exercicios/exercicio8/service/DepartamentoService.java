package com.exercicios.exercicio8.service;

import com.exercicios.exercicio8.entity.Departamento;
import com.exercicios.exercicio8.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    public Departamento getById(Long id) {
        return departamentoRepository.findById(id).orElseThrow(()-> new RuntimeException("Departamento nao encontrado"));
    }

    public List<Departamento> getAll(){
        return departamentoRepository.findAll();
    }

    public Departamento save(Departamento Departamento){
        return departamentoRepository.save(Departamento);
    }

    public void deleteById(Long id){
        departamentoRepository.deleteById(id);
    }


}
