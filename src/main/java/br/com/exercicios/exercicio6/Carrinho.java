package br.com.exercicios.exercicio6;

import java.util.*;

public final class Carrinho {
    private final List<ItemCarrinho> itens;
    private final double cupomPercentual; // 0.0 .. 0.3

    public Carrinho(List<ItemCarrinho> itens, double cupomPercentual) {
        this.itens = Collections.unmodifiableList(new ArrayList<>(itens));
        if (cupomPercentual < 0 || cupomPercentual > 0.3) throw new IllegalArgumentException("Cupom inválido");
        this.cupomPercentual = cupomPercentual;
    }

    public List<ItemCarrinho> getItens() { return itens; }
    public Carrinho adicionar(ItemCarrinho item) {
        List<ItemCarrinho> copia = new ArrayList<>(itens); copia.add(item); return new Carrinho(copia, cupomPercentual);
    }
    public Carrinho remover(String produtoId) {
        List<ItemCarrinho> copia = new ArrayList<>(); for (ItemCarrinho i : itens) if (!i.getProdutoId().equals(produtoId)) copia.add(i);
        return new Carrinho(copia, cupomPercentual);
    }
    public Carrinho aplicarCupom(double percentual) {
        if (percentual < 0 || percentual > 0.3) throw new IllegalArgumentException("Cupom deve ser <= 30%");
        return new Carrinho(itens, percentual);
    }
}
