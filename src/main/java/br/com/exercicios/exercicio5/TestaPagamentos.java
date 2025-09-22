package br.com.exercicios.exercicio5;

import java.math.BigDecimal;

public class TestaPagamentos {
    public static void main(String[] args) {
        FormaPagamento cartao = new CartaoCredito("4111111111111111","Fulano","12/25");
        FormaPagamento boleto = new Boleto("23790000000000000000000000000000000000000000");
        FormaPagamento pix = new Pix("usuario@email.com");
        try {
            cartao.processarPagamento(new BigDecimal("100.00"));
            boleto.processarPagamento(new BigDecimal("50.00"));
            pix.processarPagamento(new BigDecimal("10.00"));
        } catch (PagamentoInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
