package Heranca;

import java.math.BigDecimal;

public class Funcionario {
    protected String nome;

    protected BigDecimal salario ;

    public String getNome() {
        return nome;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public Funcionario(String nome, BigDecimal salario) {
        validaValores(salario);
        this.salario = salario;
        this.nome = nome;
    }
    public BigDecimal calcularBonus(){
        BigDecimal valorDoBonus = this.salario.multiply(new BigDecimal ("0.06"));
        return this.salario.add(valorDoBonus);
    }
    public void validaValores(BigDecimal valor){
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do salário não deve ser negativo");
        }
    }
}
