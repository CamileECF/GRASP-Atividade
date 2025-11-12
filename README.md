Sistema de Cadastro de Produtos (GRASP em Java)

Este projeto foi desenvolvido com o objetivo de aplicar **dois princípios GRASP** — **Creator** e **Controller** — em um pequeno sistema Java de **cadastro de produtos**.

O sistema é simples, baseado em console, e demonstra como dividir responsabilidades corretamente entre as classes, mantendo **baixo acoplamento** e **alta coesão**, conforme os princípios de **boas práticas de design orientado a objetos**.

Objetivos da Atividade

- Aplicar **dois princípios GRASP** (General Responsibility Assignment Software Patterns);
- Demonstrar **organização modular** de um sistema simples;
- Implementar e justificar o uso dos padrões escolhidos;
- Compartilhar o código em um repositório GitHub/GitLab.

Tecnologias Utilizadas

Estrutura do Projeto

src/
├── main.java
 └──Main.java
├── controller/
│ └── ProdutoController.java
├── model/
│ └── Produto.java
└── service/
└── ProdutoService.java

Padrões GRASP Aplicados

1. Creator**
- Onde:Classe `ProdutoService`
- Descrição:  
  O padrão Creator sugere que a responsabilidade de criar objetos deve ser atribuída à classe que possui ou usa intensivamente as informações necessárias para criar esses objetos.  
- Aplicação:  
  `ProdutoService` cria instâncias de `Produto`, pois ela gerencia a lista e os dados de produtos.
- Benefício:
  Garante *baixo acoplamento* e *alta coesão*, pois o `Controller` não precisa conhecer os detalhes de como criar um produto.

2. Controller
- Onde: Classe `ProdutoController`
- Descrição:  
  O Controller coordena as operações entre a interface do usuário (Main) e as classes de negócio (Service e Model).  
- Aplicação:  
  `ProdutoController` recebe comandos da interface (usuário) e delega as ações para o `ProdutoService`.
- Benefício:  
  Centraliza o controle do fluxo e evita que a interface tenha lógica de negócio, mantendo **responsabilidades bem definidas**.

Execute o programa:

Exemplo de Uso
Entrada:

 - Adicionar Produto
2 - Listar Produtos
0 - Sair
Escolha: 1
Nome do produto: Caneta
Preço: 2.50
Produto adicionado!
Saída:
--- Produtos cadastrados ---
Caneta - R$ 2.5
