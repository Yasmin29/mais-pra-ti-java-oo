package Abstracao;

import java.math.BigDecimal;

public class CartaoDeCredito extends FormaPagamento{
    String numeroCartaoCredito;
    Integer cvv;
    BigDecimal limite;

    public CartaoDeCredito(String numeroCartaoCredito, Integer cvv, BigDecimal limite){
        this.numeroCartaoCredito = numeroCartaoCredito;
        this. cvv = cvv;
        this.limite = limite;
    }

    @Override
    public void validarPagamento() {
        if (numeroCartaoCredito == null || numeroCartaoCredito.length() != 16){
            throw new PagamentoInvalidoException("Número de cartão deve ter 16 números");
        }
        System.out.println("Forma de pagamento aprovado");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        if(valor.compareTo(limite) > 0){
            throw new PagamentoInvalidoException("Compra negada, valor está acima do limite do cartão.");
        } else if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor de compra deve ser maior que R$ 0.");
        }
        System.out.println("Pagamento processado com sucesso!");
    }
}
