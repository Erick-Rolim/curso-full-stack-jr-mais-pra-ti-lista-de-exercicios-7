package br.com.exercicios.exercicio5;

import java.math.BigDecimal;

public class Boleto extends FormaPagamento {
    private String linhaDigitavel;
    public Boleto(String linha) { this.linhaDigitavel = linha; }
    @Override public void validarPagamento() {
        if (linhaDigitavel == null || !linhaDigitavel.matches("\\d{47}|\\d{48}")) throw new IllegalArgumentException("Boleto inválido");
    }
    @Override public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        try { validarPagamento(); } catch (IllegalArgumentException e) { throw new PagamentoInvalidoException(e.getMessage()); }
        System.out.println("Processando boleto: R$ " + valor);
    }
}
