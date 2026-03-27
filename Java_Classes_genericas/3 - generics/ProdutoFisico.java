
public class ProdutoFisico extends ProdutoX {
    private double peso;

    public ProdutoFisico(String nome, double preco, double peso) {
        super(nome, preco);
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "ProdutoFisico{nome='" + getNome() + "', preco=" + getPreco() + ", peso=" + peso + "kg}";
    }
}