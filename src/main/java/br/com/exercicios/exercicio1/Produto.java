package br.com.exercicios.exercicio1;

public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        this.nome = nome;
    }

    public double getPreco() { return preco; }
    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco;
    }

    public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }
    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) throw new IllegalArgumentException("Quantidade não pode ser negativa");
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    @Override
    public String toString() {
        return nome + " | R$ " + preco + " | Estoque: " + quantidadeEmEstoque;
    }

    // teste rápido
    public static void main(String[] args) {
        Produto p = new Produto("Notebook", 3000, 10);
        System.out.println(p);
        p.setPreco(3500);
        p.setQuantidadeEmEstoque(5);
        System.out.println("Atualizado: " + p);
        try { p.setPreco(-10); } catch (IllegalArgumentException e) { System.out.println("Erro: " + e.getMessage()); }
    }
}
