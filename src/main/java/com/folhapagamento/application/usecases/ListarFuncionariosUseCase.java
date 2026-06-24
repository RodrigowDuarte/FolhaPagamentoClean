package com.folhapagamento.application.usecases;

import com.folhapagamento.domain.entities.Funcionario;
import com.folhapagamento.domain.repositories.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarFuncionariosUseCase {

    private final FuncionarioRepository repository;

    public ListarFuncionariosUseCase(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public List<Funcionario> executar() {
        return repository.findAll();
    }
}