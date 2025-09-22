package br.com.exercicios.exercicio8;

import java.util.List;

public class Pedido {
    private final String cep;
    private final List<String> itens;
    private final CalculadoraFrete calculadoraFrete;

    public Pedido(String cep, List<String> itens, CalculadoraFrete calculadoraFrete) {
        this.cep = cep; this.itens = itens; this.calculadoraFrete = calculadoraFrete;
    }

    public String getCep() { return cep; }
    public List<String> getItens() { return itens; }
    public java.math.BigDecimal calcularFrete() {
        if (calculadoraFrete == null) throw new IllegalStateException("Calculadora não definida");
        return calculadoraFrete.calcular(this);
    }
}
