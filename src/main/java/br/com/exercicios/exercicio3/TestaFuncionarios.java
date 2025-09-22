package br.com.exercicios.exercicio3;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class TestaFuncionarios {
    public static void main(String[] args) {
        List<Funcionario> lista = Arrays.asList(
                new Gerente("Ana", new BigDecimal("10000")),
                new Desenvolvedor("João", new BigDecimal("6000"))
        );
        for (Funcionario f : lista) {
            System.out.println(f.getNome() + " - salário: " + f.getSalario() + " - bônus: " + f.calcularBonus());
        }
    }
}
