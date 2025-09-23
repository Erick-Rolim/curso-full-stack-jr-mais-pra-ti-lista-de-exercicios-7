package br.com.exercicios.exercicio8;

import java.math.BigDecimal;

public class FreteSedex implements CalculadoraFrete {
    @Override public BigDecimal calcular(Pedido pedido) {
        validarCep(pedido.getCep());
        return new BigDecimal("30.00");
    }
    private void validarCep(String cep) {
        if (cep == null || !cep.matches("\\d{8}")) throw new IllegalArgumentException("CEP inválido");
    }
}
