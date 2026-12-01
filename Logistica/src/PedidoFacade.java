/**
 * Padrão Facade:
 * Fornece uma interface única e simplificada (processarPedido) para coordenar
 * os subsistemas de estoque, pagamento e remessa durante o atendimento de um pedido.
 */
public class PedidoFacade {
	/**
     * Executa o fluxo completo de atendimento do pedido na ordem exigida:
     * 1. Verifica disponibilidade no estoque.
     * 2. Efetua o pagamento.
     * 3. Dispara a remessa do produto.
     */
    public boolean processarPedido(Produto produto) {
        if (produto == null) {
            System.out.println("[Facade] Pedido inválido: produto nulo.");
            return false;
        }

        System.out.println("=== Iniciando processamento do pedido: " + produto.name + " ===");

        if (!ServicoEstoque.isAvailable(produto)) {
            System.out.println("[Facade] Pedido interrompido: produto sem estoque.");
            return false;
        }

        if (!ServicoPagamento.makePayment()) {
            System.out.println("[Facade] Pedido interrompido: falha no pagamento.");
            return false;
        }

        ServicoRemessa.shipProduct(produto);
        System.out.println("=== Pedido concluído com sucesso! ===\n");
        return true;
    }
}
