# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina **55PPR — Padrões de Projeto** (Engenharia de Software — UDESC CEAVI), Prof. Ivens Diego Müller.

Núcleo de uma plataforma de pedidos e delivery para restaurantes do Alto Vale do Itajaí, com foco em um modelo de domínio bem projetado, em que cada padrão de projeto resolve um problema real do negócio.

## Integrantes

| Nome                               | Responsabilidades na E1 |
|------------------------------------|---|
| Maria Heloisa Witt                 | Modelo de domínio, `Pedido`, Singleton (RF01, RF02, RF03), README e diagrama geral |
| Marlon Waltrich Martins dos Santos | Factory Method e Abstract Factory (RF04, RF05) |

## Como compilar e executar

**Requisitos:** Java 17 ou superior. Não há frameworks nem bibliotecas externas.

**Pelo IntelliJ IDEA**

1. Abra a pasta do projeto (`File → Open`).
2. Abra `src/rangoja/Main.java`.
3. Clique no botão ▶ ao lado do método `main`.

**Pelo terminal** (na raiz do projeto)

```bash
javac -d out $(find src -name "*.java")
java -cp out rangoja.Main
```

No Windows (PowerShell):

```powershell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out rangoja.Main
```

A demonstração roda pela classe `Main`, que executa um roteiro com uma seção para cada requisito (RF01 a RF05). Os dados ficam em memória e são criados no próprio roteiro.

## Funcionalidades

| Código | Funcionalidade | Padrão | Situação |
|---|---|---|---|
| RF01 | Cadastrar restaurantes e itens de cardápio (nome, descrição, preço, categoria e tempo de preparo) | — | Concluído |
| RF02 | Criar pedidos com um ou mais itens e calcular o subtotal, recusando itens de outro restaurante | — | Classes prontas; demonstração aguarda as subclasses de `Pedido` |
| RF03 | Configurações globais (taxa de serviço e raio máximo de entrega) e geração de ids únicos (`PED-000001`...) | Singleton | Concluído |
| RF04 | Criar pedidos conforme o canal de venda (aplicativo, balcão, telefone), cada um com suas regras | Factory Method | Em andamento |
| RF05 | Pagar o pedido por diferentes provedores (PagFácil e Banco do Vale), cada um com processador, comprovante e antifraude compatíveis | Abstract Factory | Em andamento |

## Estrutura do projeto

```
src/rangoja/
├── Main.java        ponto de montagem e roteiro de demonstração
├── dominio/         Categoria, ItemCardapio, Restaurante, CatalogoRestaurantes,
│                    Cliente, Entregador, ItemPedido
├── pedido/          Pedido, CalculadoraValores (e subclasses de Pedido)
├── config/          Configuracao, ConfiguracaoPlataforma, GeradorIdPedido
├── canal/           criadores do Factory Method
└── pagamento/       Abstract Factory de pagamento (pagfacil/, bancodovale/)
docs/
├── padroes.md       problema, participantes, diagrama e alternativa descartada de cada padrão
└── img/             diagramas
```

A documentação dos padrões está em [`docs/padroes.md`](docs/padroes.md).

## Valores monetários com BigDecimal

Todos os valores em dinheiro (preços, subtotais, taxas e totais) usam `BigDecimal`, não `double`. O `double` guarda números em base 2 e não representa exatamente valores como 0,10 ou 29,90. Somas e multiplicações acumulam pequenos erros (por exemplo, `0.1 + 0.2` resulta em `0.30000000000000004`), o que é inaceitável em cálculos de dinheiro.

Regras adotadas no projeto:

- os valores são criados a partir de texto (`new BigDecimal("29.90")`) e nunca a partir de `double` (`new BigDecimal(29.90)`), que já carregaria o erro;
- divisões informam a escala e o arredondamento (`divide(..., 2, RoundingMode.HALF_UP)`), para o resultado sempre ter duas casas decimais.

## Uso de inteligência artificial

O grupo usou o **Claude** (Anthropic) como ferramenta de apoio para:

- organizar o roteiro de trabalho da E1 (divisão de tarefas, branches e ordem de implementação);
- tirar dúvidas e revisões documentais

Todo o código foi revisado, testado e compreendido pelos integrantes, que podem explicar qualquer parte dele.