package com.folhapagamento.domain.repositories;

import com.folhapagamento.domain.entities.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}