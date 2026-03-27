public class Main {
    public static void main(String[] args) {
        Pedido<ProdutoX> pedido = new Pedido<>();

        pedido.adicionar(new ProdutoFisico("Notebook", 3500.00, 2.5));
        pedido.adicionar(new ProdutoLogistica("Produto 291", 199.90, "estante 1 posição 4"));
        pedido.adicionar(new ProdutoX("Produto Genérico", 50.00));

        pedido.mostrarLista();
    }
}

