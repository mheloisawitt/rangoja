# Padrões de Projeto — RangoJá

E# Padrões de Projeto — RangoJá

Este documento descreve, para cada padrão aplicado, o problema que ele resolve, as classes participantes, um diagrama de classes e a alternativa descartada.

| Entrega | Padrão | Requisito |
|---|---|---|
| E1 | Singleton | RF03 |
| E1 | Factory Method | RF04 |
| E1 | Abstract Factory | RF05 |

---

## Singleton

### Problema

O RF03 exige duas coisas que precisam ser **únicas em todo o sistema**:

1. **Configurações globais da plataforma** (taxa de serviço e raio máximo de entrega). Se cada parte do sistema criasse a sua própria configuração, poderiam existir "várias verdades" ao mesmo tempo: uma tela calculando com taxa de 5% e outra com 10%. Uma mudança feita num lugar não apareceria nos outros.
2. **Geração dos números de pedido** (`PED-000001`, `PED-000002`...). Se cada canal de venda tivesse o seu próprio gerador, cada um começaria do 1, e o aplicativo e o balcão gerariam, os dois, um `PED-000001`. O número deixaria de identificar o pedido.

O Singleton garante que existe **uma única instância** de cada uma dessas classes e oferece um ponto de acesso a ela.

### Participantes

| Classe | Caminho | Papel |
|---|---|---|
| `ConfiguracaoPlataforma` | `src/rangoja/config/ConfiguracaoPlataforma.java` | Singleton que guarda a taxa de serviço e o raio máximo |
| `GeradorIdPedido` | `src/rangoja/config/GeradorIdPedido.java` | Singleton que gera os números de pedido em sequência |
| `Configuracao` | `src/rangoja/config/Configuracao.java` | Interface (somente leitura) que as outras classes recebem no lugar do Singleton |
| `CalculadoraValores` | `src/rangoja/pedido/CalculadoraValores.java` | Cliente que recebe a `Configuracao` pelo construtor |
| `CanalVenda` | `src/rangoja/canal/CanalVenda.java` | Cliente que recebe o `GeradorIdPedido` pelo construtor |
| `Main` | `src/rangoja/Main.java` | Único ponto que chama `getInstance()` e repassa as instâncias |

As duas classes seguem o **Singleton clássico com inicialização ansiosa**:

- construtor `private`: nenhuma classe de fora consegue fazer `new`;
- campo `private static final INSTANCIA`, criado quando a classe é carregada pela JVM;
- método `public static getInstance()`, que apenas devolve a instância.

A inicialização ansiosa é **segura com várias threads** sem precisar de `synchronized`: a JVM garante que a carga da classe acontece uma única vez, então duas threads nunca criam duas instâncias. Além disso:

- os atributos da `ConfiguracaoPlataforma` são `volatile`, para que uma mudança feita por uma thread seja vista na hora pelas outras;
- o contador do `GeradorIdPedido` é um `AtomicLong`; o `getAndIncrement()` lê e incrementa numa operação só, então duas threads nunca recebem o mesmo número;
- as duas classes são `final`, para que ninguém crie uma subclasse e contorne o controle da instância.

### Diagrama

![singleton.png](img/singleton.png)

### Riscos do padrão

1. **Estado global.** A instância única pode ser alterada de qualquer lugar que tenha acesso a ela, e a mudança afeta o sistema inteiro. No próprio projeto isso aparece na demonstração: a `demoRF03` muda a taxa de serviço para 8%, e todos os cálculos feitos depois (RF04 e RF05) passam a usar 8%. Se a mudança não fosse intencional, seria um erro difícil de rastrear.
2. **Dependência escondida.** Se uma classe chamasse `ConfiguracaoPlataforma.getInstance()` dentro dos seus métodos, a assinatura dela não mostraria que ela depende da configuração. Quem lesse só o construtor não saberia disso.
3. **Dificuldade de testar.** Como a instância é única e vive durante toda a execução, um teste não consegue usar uma configuração própria (por exemplo, taxa de 0%), e o estado deixado por um teste vaza para o seguinte. No `GeradorIdPedido`, por exemplo, não há como voltar o contador para 1.
4. **Mistura de responsabilidades.** Além do seu trabalho (guardar a configuração ou gerar números), a classe também passa a controlar o próprio ciclo de vida (quantas instâncias existem e quando são criadas).
5. **Acoplamento à classe concreta.** Quem chama `getInstance()` fica preso àquela classe e não pode receber outra implementação.

### Como evitamos a dependência escondida

- **Só a `Main` chama `getInstance()`.** Ela funciona como ponto de montagem: obtém as instâncias uma vez e repassa para quem precisa. Nenhuma outra classe do projeto chama `getInstance()` (conferido com a busca global do IntelliJ).
- **A `CalculadoraValores` recebe uma `Configuracao` pelo construtor**, e não a `ConfiguracaoPlataforma`. Assim:
    - a dependência fica visível na assinatura do construtor;
    - a calculadora só consegue **ler** a taxa, porque a interface não tem setters;
    - num teste, bastaria passar outra implementação de `Configuracao` (por exemplo, com taxa fixa de 0%), sem tocar no Singleton.
- **Os canais de venda recebem o `GeradorIdPedido` pelo construtor** (`new CanalTelefone(gerador)`), em vez de buscá-lo por conta própria.


### Alternativas descartadas

- **Fazer `new` da configuração e do gerador em cada classe.** Criaria várias instâncias independentes: taxas diferentes em cada parte do sistema e números de pedido repetidos entre os canais. É exatamente o problema que o RF03 pede para evitar.
- **Singleton preguiçoso sem `synchronized`** (criar a instância só na primeira chamada, com `if (instancia == null) instancia = new ...`). Com várias threads, duas podem passar pelo `if` ao mesmo tempo e criar duas instâncias.
- **Singleton preguiçoso com `getInstance()` `synchronized`.** Funciona, mas paga o custo da sincronização em toda chamada, sem ganho real: os dois objetos são leves e sempre usados, então não há motivo para adiar a criação.
- **Classe utilitária só com métodos e atributos `static`.** Não pode implementar a interface `Configuracao` nem ser passada como parâmetro, então não permitiria a injeção pelo construtor descrita acima.

---

## Factory Method

_(seção a cargo da Pessoa 2 — branch 0006)_

### Problema

### Participantes

### Diagrama

### Alternativa descartada

---

## Abstract Factory

_(seção a cargo da Pessoa 2 — branch 0006)_

### Problema

### Participantes

### Diagrama

### Alternativa descartada

## 2. Factory Method (RF04)

### Problema

### Classes participantes

### Diagrama

### Alternativa descartada

## 3. Abstract Factory (RF05)

### Problema

### Classes participantes

### Diagrama

### Alternativa descartada