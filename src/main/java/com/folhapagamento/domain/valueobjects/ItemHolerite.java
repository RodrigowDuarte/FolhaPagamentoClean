package com.folhapagamento.domain.valueobjects;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ItemHolerite {

    private String descricao;
    private Double valor;
    private TipoItem tipo;

    public enum TipoItem {
        ACRESCIMO, DESCONTO
    }
}