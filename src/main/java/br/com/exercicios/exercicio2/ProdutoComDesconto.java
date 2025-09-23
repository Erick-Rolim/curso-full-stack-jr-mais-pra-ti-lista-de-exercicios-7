package br.com.exercicios.exercicio2;

import br.com.exercicios.exercicio1.Produto;

public class ProdutoComDesconto extends Produto {

    private final double desconto; // em %
    // em %

    public ProdutoComDesconto(String nome, double preco, double desconto) {
        super(nome, preco, 1); // quantidade padrão 1, você pode ajustar se quiser
        if (desconto < 0 || desconto > 50)
            throw new IllegalArgumentException("Desconto deve ser entre 0 e 50%");
        this.desconto = desconto;
    }

    // Aplica o desconto diretamente no preço do produto
    public void aplicarDesconto() {
        double novoPreco = getPreco() - (getPreco() * desconto / 100);
        setPreco(novoPreco);
    }

    // Retorna o preço com desconto sem alterar o preço original
    public double calcularPrecoComDesconto() {
        return getPreco() - (getPreco() * desconto / 100);
    }

    public static void main(String[] args) {
        ProdutoComDesconto pd = new ProdutoComDesconto("Teclado", 200.0, 15); // desconto de 15%
        System.out.println("Produto: " + pd.getNome() +
                " | Preço original: " + pd.getPreco() +
                " | Preço com desconto: " + pd.calcularPrecoComDesconto());

        // Também é possível aplicar o desconto diretamente
        pd.aplicarDesconto();
        System.out.println("Preço após aplicar desconto: " + pd.getPreco());
    }
}
