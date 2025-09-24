package um;

public class Encapsulamento extends Produto {


    @Override
    public double aplicarDesconto(double porcentagem, double valorProduto) {
        return super.aplicarDesconto(porcentagem, valorProduto);
    }
}
