package Abstracao;

public class PagamentoInvalidoException extends RuntimeException {
    public PagamentoInvalidoException(String mensagem){
        super(mensagem);
    }

    public PagamentoInvalidoException(String mensagm, Throwable causa){
        super(mensagm, causa);
    }
}
