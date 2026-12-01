
public class MainLogistica {
	public static void main(String[] args) {
        // Cria o produto a ser comprado
        Produto notebook = new Produto(101, "Notebook Ultraleve");

        // O cliente interage apenas com a Facade, sem conhecer os detalhes dos subsistemas
        PedidoFacade pedidoFacade = new PedidoFacade();
        pedidoFacade.processarPedido(notebook);
    }
}
