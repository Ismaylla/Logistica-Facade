// Conteúdo de src/ServicoEstoque.java

public class ServicoEstoque {
    // Método estático para simular verificação de estoque
    public static boolean isAvailable(Produto product){
        /*Verifica se o produto está disponível no estoque*/
        System.out.println("-> [Estoque] Verificando disponibilidade do Produto ID " + product.productId + "...");
        return true; // Simulação: Sempre disponível
    }
}