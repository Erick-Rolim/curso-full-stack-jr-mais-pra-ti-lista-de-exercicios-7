package br.com.exercicios.exercicio5;

import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {
    private String numero, nomeTitular, validade;
    public CartaoCredito(String numero, String nomeTitular, String validade) {
        this.numero = numero; this.nomeTitular = nomeTitular; this.validade = validade;
    }
    @Override public void validarPagamento() {
        if (numero == null || !numero.matches("\\d{13,19}")) throw new IllegalArgumentException("Número do cartão inválido");
    }
    @Override public void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        try { validarPagamento(); } catch (IllegalArgumentException e) { throw new PagamentoInvalidoException(e.getMessage()); }
        System.out.println("Processando cartão: R$ " + valor);
    }
}
