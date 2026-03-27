
public class ProdutoLogistica extends ProdutoX {
    private String cordenadas;

    public ProdutoLogistica(String nome, double preco, String cordenadas) {
        super(nome, preco);
        this.cordenadas = cordenadas;
    }

    @Override
    public String toString() {
        return "ProdutoLogistica{nome='" + getNome() + "', preco=" + getPreco() + ", Posicao/cordenadas='" + cordenadas + "'}";
    }
}