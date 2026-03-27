
import java.util.ArrayList;
import java.util.List;

public class Pedido<T extends ProdutoX> {  
    private List<T> produtos = new ArrayList<>();

    public void adicionar(T produto) {
        produtos.add(produto);
        System.out.println("Produto adicionado: " + produto.getNome());
    }

    public void mostrarLista() {
        System.out.println("\n=== Lista de Produtos do Pedido ===");
        for (T p : produtos) {
            System.out.println(p);
        }
    }
}
