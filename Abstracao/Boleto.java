package Abstracao;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Boleto extends FormaPagamento{

    String numeroBoleto;
    LocalDate vencimento;
    LocalDate dataAtual = LocalDate.now();

    public Boleto(String numeroBoleto, LocalDate vencimento){
        this.numeroBoleto = numeroBoleto;
        this.vencimento = vencimento;
    }

    @Override
    public void validarPagamento() {
        if (numeroBoleto == null || numeroBoleto.length() != 16){
            throw new PagamentoInvalidoException("Número de cartão deve ter 16 números");
        }
        System.out.println("Forma de pagamento aprovado");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        if (dataAtual.isAfter(vencimento)){
            throw new PagamentoInvalidoException("Não foi possível efetuar pagamento pois excedeu a data de vencimento.");
        }
        System.out.println("Pagamento processado com sucesso!");
    }
}
