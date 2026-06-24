package com.folhapagamento.application.usecases;

import com.folhapagamento.domain.entities.Funcionario;
import com.folhapagamento.domain.entities.Holerite;
import com.folhapagamento.domain.repositories.HoleriteRepository;
import com.folhapagamento.domain.valueobjects.ItemHolerite;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CalcularFolhaUseCase {

    private final HoleriteRepository holeriteRepository;

    public CalcularFolhaUseCase(HoleriteRepository holeriteRepository) {
        this.holeriteRepository = holeriteRepository;
    }

    public Holerite executar(Funcionario funcionario, List<ItemHolerite> itens) {
        Holerite holerite = new Holerite();
        holerite.setFuncionario(funcionario);
        holerite.setDataPagamento(LocalDate.now());
        holerite.setSalarioBase(funcionario.getSalario());

        if (itens != null) {
            itens.forEach(item -> holerite.adicionarItem(
                item.getDescricao(), item.getValor(), item.getTipo()
            ));
        }

        holerite.calcularSalarioLiquido();
        return holeriteRepository.save(holerite);
    }
}