package um;

public class Produto {
    private String nome;
    private Double preco;
    private Integer quantidadeEmEstoque;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null) {
            throw new IllegalArgumentException("Nome não pode ser nulo");
        } else {
            this.nome = nome;
        }
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        } else {
            this.preco = preco;
        }
    }

    public Integer getQuantidadeEmEstoque() {
        return quantidadeEmEstoque;
    }

    public void setQuantidadeEmEstoque(Integer quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0) {
            throw new IllegalArgumentException("Quantidade em estoque não pode ser negativo.");
        } else {
            this.quantidadeEmEstoque = quantidadeEmEstoque;
        }
    }

    public double aplicarDesconto(double porcentagem, double valorProduto){
        if (porcentagem >= 0 && porcentagem <= 50){
            double porcentagemDividida = porcentagem / 100;
            double totalDesconto = porcentagemDividida * valorProduto;
            double total = valorProduto - totalDesconto;
            return total;
        } else {
            throw new IllegalArgumentException("Porcentagem deve ser entre 0% e 50%");
        }
    }

    public static void main(String[] args){
        Produto produto = new Produto();
        produto.setNome("null");
        produto.setPreco(100.0);
        produto.setQuantidadeEmEstoque(10);

    }
}
