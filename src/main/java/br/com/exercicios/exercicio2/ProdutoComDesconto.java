package br.com.exercicios.exercicio2;

import br.com.exercicios.exercicio1.Produto;

public class ProdutoComDesconto extends Produto {
    public ProdutoComDesconto(String nome, double preco, int qtd) {
        super(nome, preco, qtd);
    }

    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) throw new IllegalArgumentException("Desconto deve ser entre 0 e 50%");
        double novoPreco = getPreco() - (getPreco() * porcentagem / 100);
        setPreco(novoPreco);
    }

    public static void main(String[] args) {
        ProdutoComDesconto p = new ProdutoComDesconto("Celular", 2000, 5);
        System.out.println("Preço antes: " + p.getPreco());
        p.aplicarDesconto(20);
        System.out.println("Preço depois: " + p.getPreco());
        try { p.aplicarDesconto(80); } catch (IllegalArgumentException e) { System.out.println("Erro: " + e.getMessage()); }
    }
}
