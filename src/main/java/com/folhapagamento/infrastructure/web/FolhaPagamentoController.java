package com.folhapagamento.infrastructure.web;

import com.folhapagamento.application.usecases.AdicionarFuncionarioUseCase;
import com.folhapagamento.application.usecases.CalcularFolhaUseCase;
import com.folhapagamento.application.usecases.ListarFuncionariosUseCase;
import com.folhapagamento.domain.entities.Funcionario;
import com.folhapagamento.domain.entities.Holerite;
import com.folhapagamento.domain.valueobjects.ItemHolerite;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/folha")
public class FolhaPagamentoController {

    private final AdicionarFuncionarioUseCase adicionarUseCase;
    private final ListarFuncionariosUseCase listarUseCase;
    private final CalcularFolhaUseCase calcularUseCase;

    public FolhaPagamentoController(AdicionarFuncionarioUseCase adicionarUseCase,
                                    ListarFuncionariosUseCase listarUseCase,
                                    CalcularFolhaUseCase calcularUseCase) {
        this.adicionarUseCase = adicionarUseCase;
        this.listarUseCase = listarUseCase;
        this.calcularUseCase = calcularUseCase;
    }

    @PostMapping("/funcionarios")
    public ResponseEntity<Funcionario> adicionar(@RequestBody Funcionario funcionario) {
        return ResponseEntity.ok(adicionarUseCase.executar(funcionario));
    }

    @GetMapping("/funcionarios")
    public ResponseEntity<List<Funcionario>> listar() {
        return ResponseEntity.ok(listarUseCase.executar());
    }

    @PostMapping("/calcular/{funcionarioId}")
    public ResponseEntity<Holerite> calcular(@PathVariable Long funcionarioId,
                                             @RequestBody List<ItemHolerite> itens) {
        
        Funcionario funcionario = null; 
        return ResponseEntity.ok(calcularUseCase.executar(funcionario, itens));
    }
}