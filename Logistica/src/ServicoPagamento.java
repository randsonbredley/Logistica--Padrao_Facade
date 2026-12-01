/**
 * Subsistema responsável por processar o pagamento do pedido.
 */
public class ServicoPagamento {
	public static boolean makePayment() {
        /* Conecta-se a um serviço externo para efetuar o pagamento */
		System.out.println("[Pagamento] Processando pagamento junto ao serviço externo...");
        return true;
    }
}
