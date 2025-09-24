package Heranca;

import java.math.BigDecimal;

public class Gerente extends Funcionario {
    public Gerente(String nome, BigDecimal salario){
        super(nome,salario);
    }

    @Override
    public BigDecimal calcularBonus(){
        BigDecimal valorDoBonus = this.salario.multiply(new BigDecimal("0.20"));
        return this.salario.add(valorDoBonus);
    }
}
