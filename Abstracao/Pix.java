package Abstracao;

import java.math.BigDecimal;

public class Pix extends FormaPagamento{
    String chavePix;
    public Pix (String chavePix){
        this.chavePix = chavePix;
    }

    @Override
    public void validarPagamento() {
        if (chavePix == null || chavePix.length() != 8){
            throw new PagamentoInvalidoException("Chave pix inválida");
        }
        System.out.println("Forma de pagamento aprovado");
    }

    @Override
    public void processarPagamento(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PagamentoInvalidoException("Valor de compra deve ser maior que R$ 0.");
        }
        System.out.println("Pagamento processado com sucesso!");
    }
}
