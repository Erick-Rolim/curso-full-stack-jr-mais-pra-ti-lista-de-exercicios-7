package br.com.exercicios.exercicio5;

import java.math.BigDecimal;

public class TestaPagamentos {
    public static void main(String[] args) {
        // CORRIGIDO: Removida a sintaxe "parametro:" que não existe em Java.
        FormaPagamento cartao = new CartaoCredito("4111111111111111", "Fulano", "12/25");
        FormaPagamento boleto = new Boleto("237900000000000000000000000000000000000000000000");
        FormaPagamento pix = new Pix("usuario@email.com");

        try {
            System.out.println("--- Tentando processar pagamentos ---");

            // CORRIGIDO: Removida a sintaxe "val:" que não existe em Java.
            cartao.processarPagamento(new BigDecimal("100.00"));
            boleto.processarPagamento(new BigDecimal("50.00"));
            pix.processarPagamento(new BigDecimal("10.00"));

            System.out.println("\n--- Pagamentos processados com sucesso! ---");

        } catch (PagamentoInvalidoException e) {
            System.out.println("\n!!! ERRO AO PROCESSAR PAGAMENTO: " + e.getMessage());
        }
    }
}