package br.com.exercicios.exercicio8;

import java.math.BigDecimal;
import java.util.List;

public class TestaFrete {
    public static void main(String[] args) {
        Pedido p = new Pedido("01001000", List.of("item1"), new FreteSedex());
        System.out.println("Frete Sedex: " + p.calcularFrete());

        p = new Pedido("01001000", List.of("item1"), new FretePac());
        System.out.println("Frete Pac: " + p.calcularFrete());

        // estratégia via lambda: frete grátis acima de 2 itens
        p = new Pedido("01001000", List.of("a","b","c"), pedido -> {
            if (pedido.getItens().size() > 2) return BigDecimal.ZERO;
            return new BigDecimal("5.00");
        });
        System.out.println("Frete Promo: " + p.calcularFrete());
    }
}
