// Conteúdo de src/ServicoRemessa.java

public class ServicoRemessa {
    // Método estático para simular envio do produto
    public static void shipProduct(Produto product){
        /*Conecta-se a serviço externo de logística para enviar o produto*/
        System.out.println("-> [Remessa] Enviando produto " + product.name + " para o cliente...");
        // Não retorna nada (void), apenas executa a ação.
    }
}