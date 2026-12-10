# RangoJá — Plataforma de Pedidos e Delivery

Projeto da disciplina 55PPR — Padrões de Projeto · Engenharia de Software · UDESC CEAVI  
Prof. Ivens Diego Müller · 2026/2027

## Integrantes
- Maria Heloisa Witt
- Marlon Waltrich Martins dos Santos

## Como compilar e executar
Projeto Java 17 puro, aplicação de console, sem frameworks nem bibliotecas externas.

1. No IntelliJ IDEA: **File → Open** e selecione a pasta `rangoja`.
2. Abra a classe `src/rangoja/Main.java`.
3. Clique no ▶ ao lado do método `main` (ou botão direito na classe → **Run 'Main.main()'**).

## Funcionalidades
- RF01 — Cadastro de restaurantes e itens de cardápio
- RF02 — Criação de pedidos com um ou mais itens e cálculo do subtotal
- RF03 — Configurações globais da plataforma e geração de identificadores únicos (PED-000001...)
- RF04 — Criação de pedidos conforme o canal de venda (aplicativo, balcão, telefone)
- RF05 — Pagamento por diferentes provedores (processador, comprovante e antifraude compatíveis)

## Padrões de projeto aplicados
- Singleton
- Factory Method
- Abstract Factory

A descrição de cada padrão (problema, classes participantes, diagrama e alternativa descartada) está em [`docs/padroes.md`](docs/padroes.md).

## Valores monetários
Usamos `BigDecimal` em todos os preços, taxas e totais, para evitar os erros de arredondamento do `double`.

Todo o código foi revisado e é compreendido pelos integrantes do grupo.