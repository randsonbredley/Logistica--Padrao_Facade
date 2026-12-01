# Questão 4 — Logística e Atendimento de Pedidos (Padrão Facade)

**Instituição:** Instituto Federal de Pernambuco (IFPE) — Campus Belo Jardim  
**Disciplina:** Padrões de Projetos Orientados a Objetos  
**Atividade:** Lista de Exercícios Avaliativa II  

---

## 📋 Sobre o Problema

No fluxo de atendimento de pedidos de uma loja virtual, concluir uma compra exige a coordenação sequencial de três subsistemas distintos: verificação de disponibilidade no estoque (`ServicoEstoque`), processamento financeiro (`ServicoPagamento`) e despacho logístico (`ServicoRemessa`).

Para evitar que o código cliente precise conhecer e orquestrar diretamente todos esses serviços em sequência, aplicou-se o padrão de projeto estrutural **Facade** por meio da classe `PedidoFacade`, oferecendo uma interface única e simplificada (`processarPedido`).

---

## 🏗️ Estrutura do Projeto

```text
logistica/
├── Produto.java            # Modelo de domínio que representa o item do pedido
├── ServicoEstoque.java     # Subsistema de consulta de disponibilidade
├── ServicoPagamento.java   # Subsistema de autorização de pagamento
├── ServicoRemessa.java     # Subsistema de envio e logística
├── PedidoFacade.java       # Fachada que unifica e orquestra o fluxo do pedido
└── MainLogistica.java      # Classe cliente que consome exclusivamente a Facade
```

---

## 🤖 Documentação do Uso de IA e Ajustes Realizados

Conforme as diretrizes da atividade, a Inteligência Artificial foi utilizada como apoio passo a passo. Abaixo estão documentados os prompts empregados e os ajustes realizados pela dupla sobre o código sugerido:

### 1. Prompts Utilizados
1. *"Quais passos devo seguir para modelar o domínio e aplicar o padrão Facade em um fluxo de pedidos com estoque, pagamento e remessa?"*
2. *"Como estruturar os subsistemas de estoque, pagamento e remessa mantendo simples para simular o processamento de um pedido?"*
3. *"Como criar uma classe Facade em Java que orquestre estoque, pagamento e remessa em um único método?"*
4. *"Como escrever um método main para demonstrar uma Facade de processamento de pedidos em Java?"*

### 2. Ajustes sobre as Sugestões da IA
* **Chamada Estática aos Subsistemas:** Inicialmente, a IA sugeriu instanciar objetos (`new ServicoEstoque()`, `new ServicoPagamento()` e `new ServicoRemessa()`) no construtor da `PedidoFacade`. Como os métodos fornecidos na especificação da questão são `static` (`isAvailable`, `makePayment` e `shipProduct`), removemos as instanciações desnecessárias e realizamos chamadas estáticas diretas dentro da fachada.
* **Validação de Fluxo e Feedback Visual:** Adicionamos validação para produto nulo, interrupção controlada caso o estoque ou o pagamento falhem, e mensagens de saída em cada subsistema para tornar evidente a ordem de execução durante a simulação.

---

## 📜 Histórico de Evolução (Commits)

1. `feat: cria classe Produto com atributos e construtores especificados` — Criação do modelo `Produto` conforme o enunciado.
2. `feat: implementa classes dos subsistemas de estoque, pagamento e remessa` — Implementação dos três serviços independentes com logs de simulação.
3. `feat: cria PedidoFacade para centralizar e simplificar o fluxo de pedidos` — Criação da fachada encapsulando a ordem `estoque -> pagamento -> remessa`.
4. `feat: adiciona classe MainLogistica para simular o atendimento de pedidos via Facade` — Demonstração do cliente desacoplado interagindo apenas com `PedidoFacade`.

---

## ▶️ Como Executar

```bash
javac logistica/*.java
java logistica.MainLogistica
```
