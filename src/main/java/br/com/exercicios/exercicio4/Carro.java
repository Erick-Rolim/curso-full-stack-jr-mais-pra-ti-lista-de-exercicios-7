package br.com.exercicios.exercicio4;

public class Carro implements IMeioTransporte {
    private int velocidade = 0;
    @Override public void acelerar() {
        if (velocidade >= 200) throw new IllegalStateException("Velocidade máxima atingida!");
        velocidade += 20;
        System.out.println("Carro: " + velocidade + " km/h");
    }
    @Override public void frear() {
        velocidade = Math.max(0, velocidade - 20);
        System.out.println("Carro: " + velocidade + " km/h");
    }
}
