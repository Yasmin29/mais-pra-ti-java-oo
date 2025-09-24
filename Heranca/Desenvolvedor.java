package Heranca;

import java.math.BigDecimal;

public class Desenvolvedor extends Funcionario {
    public Desenvolvedor(String nome, BigDecimal salario) {
        super(nome, salario);
    }

    @Override
    public BigDecimal calcularBonus(){
        BigDecimal valorDoBonus = this.salario.multiply(new BigDecimal("0.10"));
        return this.salario.add(valorDoBonus);
    }


}
