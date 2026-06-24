package com.folhapagamento.domain.entities;

import com.folhapagamento.domain.valueobjects.ItemHolerite;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Holerite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Funcionario funcionario;

    private LocalDate dataPagamento;
    private Double salarioBase;
    private Double salarioLiquido;

    @ElementCollection
    @CollectionTable(name = "holerite_itens", joinColumns = @JoinColumn(name = "holerite_id"))
    private List<ItemHolerite> itens = new ArrayList<>();

    public void adicionarItem(String descricao, Double valor, ItemHolerite.TipoItem tipo) {
        this.itens.add(new ItemHolerite(descricao, valor, tipo));
    }

    public void calcularSalarioLiquido() {
        double totalAcrescimos = itens.stream()
                .filter(i -> i.getTipo() == ItemHolerite.TipoItem.ACRESCIMO)
                .mapToDouble(ItemHolerite::getValor)
                .sum();

        double totalDescontos = itens.stream()
                .filter(i -> i.getTipo() == ItemHolerite.TipoItem.DESCONTO)
                .mapToDouble(ItemHolerite::getValor)
                .sum();

        this.salarioLiquido = this.salarioBase + totalAcrescimos - totalDescontos;
    }
}