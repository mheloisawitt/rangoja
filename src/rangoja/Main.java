package rangoja;

import java.math.BigDecimal;

import rangoja.config.ConfiguracaoPlataforma;
import rangoja.config.GeradorIdPedido;
import rangoja.dominio.CatalogoRestaurantes;
import rangoja.dominio.Categoria;
import rangoja.dominio.ItemCardapio;
import rangoja.dominio.Restaurante;
import rangoja.pedido.CalculadoraValores;

public class Main {

    public static void main(String[] args) {
        ConfiguracaoPlataforma config = ConfiguracaoPlataforma.getInstance();
        GeradorIdPedido gerador = GeradorIdPedido.getInstance();
        CalculadoraValores calculadora = new CalculadoraValores(config);
        CatalogoRestaurantes catalogo = new CatalogoRestaurantes();

        demoRF01(catalogo);
        demoRF02(catalogo, gerador);
        demoRF03(config, gerador);
        demoRF04(catalogo, gerador, calculadora);
        demoRF05(catalogo, gerador, calculadora);
    }

    private static void demoRF01(CatalogoRestaurantes catalogo) {
        System.out.println("\n=== RF01: restaurantes e cardápio ===");

        Restaurante lanchonete = new Restaurante("Lanchonete do Vale", "Ibirama");
        lanchonete.adicionarItem(new ItemCardapio("X-Burguer", "Pão, carne, queijo e salada",
                new BigDecimal("25.90"), Categoria.LANCHE, 15));
        lanchonete.adicionarItem(new ItemCardapio("X-Salada", "Pão, carne, alface e tomate",
                new BigDecimal("22.00"), Categoria.LANCHE, 15));
        lanchonete.adicionarItem(new ItemCardapio("Refrigerante lata", "350 ml",
                new BigDecimal("6.00"), Categoria.BEBIDA, 1));
        lanchonete.adicionarItem(new ItemCardapio("Pudim", "Fatia de pudim de leite",
                new BigDecimal("9.50"), Categoria.SOBREMESA, 5));

        Restaurante pizzaria = new Restaurante("Pizzaria Napoli", "Presidente Getúlio");
        pizzaria.adicionarItem(new ItemCardapio("Pizza Calabresa", "Grande, 8 fatias",
                new BigDecimal("49.90"), Categoria.PIZZA, 30));
        pizzaria.adicionarItem(new ItemCardapio("Pizza Margherita", "Grande, 8 fatias",
                new BigDecimal("45.00"), Categoria.PIZZA, 30));
        pizzaria.adicionarItem(new ItemCardapio("Suco natural", "Laranja, 500 ml",
                new BigDecimal("8.00"), Categoria.BEBIDA, 5));

        catalogo.cadastrar(lanchonete);
        catalogo.cadastrar(pizzaria);

        for (Restaurante r : catalogo.listarTodos()) {
            System.out.println(r);
            for (ItemCardapio item : r.getCardapio()) {
                System.out.println("  " + item);
            }
        }

        try {
            lanchonete.adicionarItem(new ItemCardapio("X-Burguer", "Repetido",
                    new BigDecimal("30.00"), Categoria.LANCHE, 15));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }

    private static void demoRF02(CatalogoRestaurantes catalogo, GeradorIdPedido gerador) {
        System.out.println("\n=== RF02: pedido e subtotal ===");
    }

    private static void demoRF03(ConfiguracaoPlataforma config, GeradorIdPedido gerador) {
        System.out.println("\n=== RF03: Singleton (configuração e ids) ===");

        ConfiguracaoPlataforma outra = ConfiguracaoPlataforma.getInstance();
        System.out.println("Mesma instância? " + (config == outra));

        System.out.println("Taxa antes: " + outra.taxaServicoPercentual() + "%");
        config.setTaxaServicoPercentual(new BigDecimal("8.0"));
        System.out.println("Taxa vista pela outra referência: " + outra.taxaServicoPercentual() + "%");

        System.out.println(gerador.proximoId() + ", " + gerador.proximoId() + ", " + gerador.proximoId());
    }

    private static void demoRF04(CatalogoRestaurantes catalogo, GeradorIdPedido gerador,
                                 CalculadoraValores calculadora) {
        System.out.println("\n=== RF04: Factory Method por canal ===");
    }

    private static void demoRF05(CatalogoRestaurantes catalogo, GeradorIdPedido gerador,
                                 CalculadoraValores calculadora) {
        System.out.println("\n=== RF05: Abstract Factory de pagamento ===");
    }
}