// Conteúdo de src/ProcessadorPedidosFacade.java

/**
 * A classe Facade que fornece uma interface simples para o processamento de pedidos.
 * Ela orquestra as chamadas dos subsistemas complexos (Estoque, Pagamento, Remessa).
 */
public class ProcessadorPedidosFacade {

    // O Facade é um ponto de entrada. Ele encapsula a complexidade,
    // mas não precisa de campos internos para os subsistemas, pois eles são estáticos.

    // 2. Método de Orquestração (Interface Simplificada)
    public boolean processarPedido(Produto produto) {
        System.out.println("\n--- [FACADE] Iniciando Processamento do Pedido ---");

        // 1. Verificar Estoque
        if (!ServicoEstoque.isAvailable(produto)) {
            System.out.println("!!! [FACADE] FALHA: Produto fora de estoque.");
            return false;
        }

        // 2. Efetuar Pagamento
        if (!ServicoPagamento.makePayment()) {
            System.out.println("!!! [FACADE] FALHA: Pagamento não aprovado.");
            return false;
        }

        // 3. Enviar Produto (Só ocorre se as etapas 1 e 2 foram True)
        ServicoRemessa.shipProduct(produto);
        
        System.out.println("--- [FACADE] Pedido Processado com Sucesso! ---");
        return true;
    }
}