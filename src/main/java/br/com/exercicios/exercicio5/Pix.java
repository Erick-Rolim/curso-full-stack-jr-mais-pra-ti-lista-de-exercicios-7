package br.com.exercicios.exercicio5;

import java.math.BigDecimal;

public class Pix extends FormaPagamento {
    private String chave;
    public Pix(String chave) { this.chave = chave; }
    @Override public void validarPagamento() {
        if (chave == null || chave.trim().isEmpty()) throw new IllegalArgumentException("Chave Pix inválida");
    }
    @Override public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        try { validarPagamento(); } catch (IllegalArgumentException e) { throw new PagamentoInvalidoException(e.getMessage()); }
        System.out.println("Processando Pix: R$ " + valor);
    }
}
