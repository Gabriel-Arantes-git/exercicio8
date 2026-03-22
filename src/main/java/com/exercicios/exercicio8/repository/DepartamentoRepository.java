package com.exercicios.exercicio8.repository;

import com.exercicios.exercicio8.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {
}
