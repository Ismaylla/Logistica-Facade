// Conteúdo de src/ServicoPagamento.java

public class ServicoPagamento {
    // Método estático para simular processamento de pagamento
    public static boolean makePayment(){
        /*Conecta-se a um serviço externo para efetuar o pagamento*/
        System.out.println("-> [Pagamento] Processando transação externa...");
        return true; // Simulação: Pagamento sempre aprovado
    }
}