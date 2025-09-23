package br.com.exercicios;

import br.com.exercicios.exercicio1.Produto;
import br.com.exercicios.exercicio2.ProdutoComDesconto;
import br.com.exercicios.exercicio3.TestaFuncionarios;
import br.com.exercicios.exercicio4.TestaTransportes;
import br.com.exercicios.exercicio5.TestaPagamentos;
import br.com.exercicios.exercicio6.TestaCarrinho;
import br.com.exercicios.exercicio7.TestaRepositorio;
import br.com.exercicios.exercicio8.TestaFrete;

import java.util.InputMismatchException; // Import necessário para o catch
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = -1; // Inicializa com valor neutro para garantir que o loop comece

        do {
            System.out.println("\n=== Menu de Exercícios ===");
            System.out.println("1 - Exercício 1: Produto");
            System.out.println("2 - Exercício 2: Produto com Desconto");
            System.out.println("3 - Exercício 3: Funcionários");
            System.out.println("4 - Exercício 4: Transportes");
            System.out.println("5 - Exercício 5: Pagamentos");
            System.out.println("6 - Exercício 6: Carrinho");
            System.out.println("7 - Exercício 7: Repositório");
            System.out.println("8 - Exercício 8: Frete");
            System.out.println("0 - Sair");

            try {
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1:
                        Produto p1 = new Produto("Notebook", 3500.0, 1);
                        Produto p2 = new Produto("Mouse", 80.0, 2);
                        System.out.println("Produto: " + p1.getNome() + " | Preço: " + p1.getPreco());
                        System.out.println("Produto: " + p2.getNome() + " | Preço: " + p2.getPreco());
                        break;
                    case 2:
                        ProdutoComDesconto pd = new ProdutoComDesconto("Teclado", 200.0, 15);
                        System.out.println("Produto: " + pd.getNome() +
                                " | Preço original: " + pd.getPreco() +
                                " | Preço com desconto: " + pd.calcularPrecoComDesconto());
                        break;
                    case 3:
                        TestaFuncionarios.main(args);
                        break;
                    case 4:
                        TestaTransportes.main(args);
                        break;
                    case 5:
                        TestaPagamentos.main(args);
                        break;
                    case 6:
                        TestaCarrinho.main(args);
                        break;
                    case 7:
                        TestaRepositorio.main(args);
                        break;
                    case 8:
                        TestaFrete.main(args);
                        break;
                    case 0:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERRO] Entrada inválida. Por favor, digite apenas um número.");
                sc.next(); // Limpa o buffer do scanner para evitar loop infinito
            }

        } while (opcao != 0);

        sc.close();
    }
}