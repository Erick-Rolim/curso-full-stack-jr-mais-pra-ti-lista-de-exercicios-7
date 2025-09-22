package br.com.exercicios.exercicio4;

import java.util.List;

public class TestaTransportes {
    public static void main(String[] args) {
        List<IMeioTransporte> meios = List.of(new Carro(), new Bicicleta(), new Trem());
        for (IMeioTransporte m : meios) {
            m.acelerar(); m.acelerar(); m.frear();
        }
    }
}
