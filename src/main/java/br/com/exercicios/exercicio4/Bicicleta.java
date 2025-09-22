package br.com.exercicios.exercicio4;

public class Bicicleta implements IMeioTransporte {
    private int velocidade = 0;
    @Override public void acelerar() {
        if (velocidade >= 50) throw new IllegalStateException("Velocidade máxima da bicicleta!");
        velocidade += 5;
        System.out.println("Bicicleta: " + velocidade + " km/h");
    }
    @Override public void frear() {
        velocidade = Math.max(0, velocidade - 5);
        System.out.println("Bicicleta: " + velocidade + " km/h");
    }
}
