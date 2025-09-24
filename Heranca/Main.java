package Heranca;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Funcionario> listaFuncionarios = new ArrayList<>();

        Desenvolvedor funcionarioDesenvolvedor = new Desenvolvedor("Yasmin", new BigDecimal("2000.00"));
        listaFuncionarios.add(funcionarioDesenvolvedor);

        Gerente funcionarioGerente = new Gerente("Silva", new BigDecimal("2000.00"));
        listaFuncionarios.add(funcionarioGerente);

        for (int i = 0; i < listaFuncionarios.size(); i++){
            System.out.println("Nome: " + listaFuncionarios.get(i).getNome());
            System.out.println("Salário: " + listaFuncionarios.get(i).getSalario());
            System.out.println("Bônus: " + listaFuncionarios.get(i).calcularBonus());
        }
    }
}
