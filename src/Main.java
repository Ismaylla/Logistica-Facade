// Conteúdo de src/Main.java

public class Main {
    public static void main(String[] args) {
        
        System.out.println("==================================================");
        System.out.println("DEMONSTRAÇÃO DO PADRÃO FACADE (Logística)");
        System.out.println("==================================================");

        // 2. Criação do Cliente (Cria o Facade)
        ProcessadorPedidosFacade facade = new ProcessadorPedidosFacade();
        
        // --- CENÁRIO DE SUCESSO ---
        Produto produtoA = new Produto(101, "Teclado Mecânico");
        System.out.println("\n*** TESTE 1: Pedido de Sucesso (Teclado Mecânico) ***");
        
        // 3. Chamada Simplificada: O Cliente só chama o Facade
        boolean sucesso = facade.processarPedido(produtoA);
        System.out.println("\nResultado final do Cliente: " + (sucesso ? "✅ PEDIDO CONCLUÍDO" : "❌ PEDIDO FALHOU"));
        
        System.out.println("\n==================================================");

        // --- CENÁRIO DE FALHA SIMULADA ---
        
        // OBS: Para simular uma falha, precisaríamos de uma lógica que mudasse o retorno dos subsistemas.
        // Como todos são estáticos e retornam true, faremos um comentário explicando a simulação:
        
        // Em um cenário real, se o estoque falhasse (retornasse false), o Facade pararia imediatamente.
        // Simulando mentalmente:
        // Se ServicoEstoque.isAvailable(produtoB) retornasse false:
        // 1. Facade chamaria ServicoEstoque.
        // 2. Facade pararia e retornaria false, sem chamar Pagamento ou Remessa.
        
        Produto produtoB = new Produto(202, "Monitor Ultra-Wide");
        System.out.println("\n*** TESTE 2: Simulação de Falha de Lógica ***");
        System.out.println("O cliente tenta processar um produto que falharia no Pagamento.");
        
        // Para simular a falha, precisaríamos alterar temporariamente o código de um subsistema,
        // mas aqui vamos manter a chamada de alto nível, entendendo que o Facade controlaria o fluxo.
        // Se quisermos que o Facade falhe, podemos forçar uma falha em uma das chamadas estáticas
        // (o que não faremos aqui para manter o código do subsistema simples).
        
        // Chamamos o Facade, esperando que ele demonstre a ordem, mesmo que o resultado seja sucesso.
        facade.processarPedido(produtoB);
        
        System.out.println("\nConclusão: O cliente usou a mesma interface simples em ambos os casos.");
    }
}