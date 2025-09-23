package br.com.exercicios.exercicio6;

import java.math.BigDecimal;
import java.util.Objects;

public final class Dinheiro {
    private final BigDecimal valor;
    private final Moeda moeda;

    public Dinheiro(BigDecimal valor, Moeda moeda) {
        if (valor == null || moeda == null) throw new IllegalArgumentException("Valor/moeda não podem ser nulos");
        if (valor.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Valor não pode ser negativo");
        this.valor = valor;
        this.moeda = moeda;
    }
    public BigDecimal getValor() { return valor; }
    public Moeda getMoeda() { return moeda; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Dinheiro)) return false;
        Dinheiro d = (Dinheiro) o; return valor.equals(d.valor) && moeda == d.moeda; }
    @Override public int hashCode() { return Objects.hash(valor, moeda); }
}
