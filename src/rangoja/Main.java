package rangoja;

import rangoja.dominio.CatalogoRestaurantes;

public class Main {

    public static void main(String[] args) {
        CatalogoRestaurantes catalogo = new CatalogoRestaurantes();

        demoRF01(catalogo);
        demoRF02(catalogo);
        demoRF03();
        demoRF04(catalogo);
        demoRF05(catalogo);
    }

    private static void demoRF01(CatalogoRestaurantes catalogo) {
        System.out.println("\n=== RF01: restaurantes e cardápio ===");
    }

    private static void demoRF02(CatalogoRestaurantes catalogo) {
        System.out.println("\n=== RF02: pedido e subtotal ===");
    }

    private static void demoRF03() {
        System.out.println("\n=== RF03: Singleton (configuração e ids) ===");
    }

    private static void demoRF04(CatalogoRestaurantes catalogo) {
        System.out.println("\n=== RF04: Factory Method por canal ===");
    }

    private static void demoRF05(CatalogoRestaurantes catalogo) {
        System.out.println("\n=== RF05: Abstract Factory de pagamento ===");
    }
}