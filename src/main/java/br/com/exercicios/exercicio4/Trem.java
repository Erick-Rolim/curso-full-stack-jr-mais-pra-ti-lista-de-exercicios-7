package br.com.exercicios.exercicio4;

public class Trem implements IMeioTransporte {
    private int velocidade = 0;
    @Override public void acelerar() {
        if (velocidade >= 300) throw new IllegalStateException("Velocidade máxima do trem!");
        velocidade += 50;
        System.out.println("Trem: " + velocidade + " km/h");
    }
    @Override public void frear() {
        velocidade = Math.max(0, velocidade - 50);
        System.out.println("Trem: " + velocidade + " km/h");
    }
}
