package com.folhapagamento.application.usecases;

import com.folhapagamento.domain.entities.Funcionario;
import com.folhapagamento.domain.repositories.FuncionarioRepository;
import org.springframework.stereotype.Service;

@Service
public class AdicionarFuncionarioUseCase {

    private final FuncionarioRepository repository;

    public AdicionarFuncionarioUseCase(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public Funcionario executar(Funcionario funcionario) {
        return repository.save(funcionario);
    }
}