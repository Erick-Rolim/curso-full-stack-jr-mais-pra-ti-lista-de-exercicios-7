package br.com.exercicios.exercicio6;

import java.util.List;

public class TestaCarrinho {
    public static void main(String[] args) {
        Carrinho c = new Carrinho(List.of(), 0.0);
        c = c.adicionar(new ItemCarrinho("produto-1", 2));
        c = c.aplicarCupom(0.2);
        System.out.println("Itens: " + c.getItens().size());
    }
}
