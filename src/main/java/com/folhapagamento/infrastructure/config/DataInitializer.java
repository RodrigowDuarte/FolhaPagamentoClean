package com.folhapagamento.infrastructure.config;

import com.folhapagamento.domain.entities.Cargo;
import com.folhapagamento.domain.entities.Funcionario;
import com.folhapagamento.domain.repositories.CargoRepository;
import com.folhapagamento.domain.repositories.FuncionarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CargoRepository cargoRepository;
    private final FuncionarioRepository funcionarioRepository;

    public DataInitializer(CargoRepository cargoRepository, FuncionarioRepository funcionarioRepository) {
        this.cargoRepository = cargoRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    @Override
    public void run(String... args) {
        if (cargoRepository.count() == 0) {
            List<Cargo> cargos = List.of(
                new Cargo(null, "Programador Junior", "Desenvolvimento Backend/Frontend", 4500.0),
                new Cargo(null, "Programador Pleno", "Desenvolvimento Full Stack", 7500.0),
                new Cargo(null, "Programador Senior", "Arquitetura e Liderança Técnica", 12000.0),
                new Cargo(null, "Analista de Sistemas", "Análise e Levantamento de Requisitos", 8000.0),
                new Cargo(null, "Gerente de Projetos", "Gestão de Equipes e Projetos", 14000.0),
                new Cargo(null, "Designer UX/UI", "Design de Interfaces", 7000.0),
                new Cargo(null, "QA Tester", "Testes Automatizados e Manuais", 6000.0),
                new Cargo(null, "DevOps Engineer", "Infraestrutura e CI/CD", 11000.0),
                new Cargo(null, "Estagiário", "Suporte e Aprendizado", 1800.0)
            );
            cargoRepository.saveAll(cargos);
        }
    }
}