package br.com.exercicios.exercicio6;

public final class ItemCarrinho {
    private final String produtoId;
    private final int quantidade;
    public ItemCarrinho(String produtoId, int quantidade) {
        if (produtoId == null || produtoId.trim().isEmpty()) throw new IllegalArgumentException("produtoId inválido");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0");
        this.produtoId = produtoId; this.quantidade = quantidade;
    }
    public String getProdutoId() { return produtoId; }
    public int getQuantidade() { return quantidade; }
}
