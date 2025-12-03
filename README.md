# 📦 Questão 4: Processamento de Pedidos com Padrão Facade

## 🎯 Objetivo do Problema

O objetivo desta atividade é **simplificar a interface** para um sistema complexo de atendimento de pedidos de e-commerce. O processo envolve a coordenação de vários subsistemas de baixo nível (Estoque, Pagamento, Remessa).

A solução foi implementada utilizando o **Padrão de Design Facade** para fornecer um único ponto de entrada (`processarPedido`), isolando o cliente (código principal) da complexidade de gerenciar a ordem e as condições de falha de cada serviço.

---

## 💻 Solução Técnica: Padrão Facade

O **Padrão Facade** (Fachada) fornece uma interface unificada e de alto nível para um conjunto de subsistemas.

1.  **Subsistemas:** As classes `ServicoEstoque`, `ServicoPagamento` e `ServicoRemessa` representam a complexidade. Todos os seus métodos são estáticos, simulando serviços de terceiros ou de infraestrutura que o Facade deve orquestrar.
2.  **O Facade:** A classe **`ProcessadorPedidosFacade`** implementa o Facade.
    * Ela contém o método simples `processarPedido(Produto produto)`.
    * Internamente, ela orquestra o fluxo complexo, verificando as condições (`if`) e chamando os métodos estáticos na ordem correta (Estoque → Pagamento → Remessa).
3.  **Cliente (`Main`):** O código cliente só interage com o Facade, provando que a complexidade foi isolada com sucesso.

---

## 📂 Estrutura do Projeto

O projeto segue a estrutura padrão de um projeto Java:
Logistica-Facade/ ├── .gitignore ├── README.md (Este arquivo) ├── src/ │ ├── Produto.java │ ├── ServicoEstoque.java (Subsistema 1) │ ├── ServicoPagamento.java (Subsistema 2) │ ├── ServicoRemessa.java (Subsistema 3) │ ├── ProcessadorPedidosFacade.java (O Facade) │ └── Main.java (Classe de teste e demonstração) └── bin/ (Arquivos .class gerados após a compilação)

---

## ▶️ Como Compilar e Executar

A partir da raiz do projeto (`Logistica-Facade/`), execute os seguintes comandos no terminal:

1.  **Compilação:** Gera os arquivos `.class` na pasta `bin/`.
    ```bash
    javac -d bin src/*.java
    ```
2.  **Execução:** Roda a classe principal, que demonstra a ordem do fluxo de trabalho e a facilidade de uso do Facade.
    ```bash
    java -cp bin Main
    ```

---

## 📝 Documentação do Processo (Histórico de Commits)

O desenvolvimento da solução foi guiado pelo auxílio obrigatório de Inteligência Artificial, com cada passo e ajuste documentado em commits, conforme exigido pela atividade.

| Hash (Exemplo) | Descrição do Commit | Foco/Etapa |
| :--- | :--- | :--- |
| `[hash_1]` | **feat: Estrutura inicial do projeto Java (src e bin)** | Configuração da estrutura básica. |
| `[hash_2]` | **feat: Adiciona classe Produto e classes de Subsistema (Estoque, Pagamento, Remessa)** | Criação dos componentes complexos que o Facade irá encapsular. |
| `[hash_3]` | **feat: Implementa ProcessadorPedidosFacade para orquestrar subsistemas** | Criação do Facade, definindo o fluxo e a lógica condicional. |
| `[hash_4]` | **feat: Criação da classe Main para demonstração do Facade** | Demonstração da interface simplificada para o cliente. |
| `[hash_5]` | **chore: Comandos finais de compilação e execução para validação** | Documentação dos comandos de teste e validação. |

*Para detalhes completos sobre os **prompts da IA** e os **ajustes realizados**, consulte as mensagens completas de cada commit no histórico do repositório.*
