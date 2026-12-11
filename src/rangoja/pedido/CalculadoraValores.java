package rangoja.pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;

import rangoja.config.Configuracao;

public class CalculadoraValores {

    private static final BigDecimal CEM = new BigDecimal("100");

    private final Configuracao config;

    public CalculadoraValores(Configuracao config) {
        if (config == null) {
            throw new IllegalArgumentException("Configuração é obrigatória");
        }
        this.config = config;
    }

    public BigDecimal taxaServico(Pedido p) {
        return p.subtotal()
                .multiply(config.taxaServicoPercentual())
                .divide(CEM, 2, RoundingMode.HALF_UP);
    }

    public BigDecimal total(Pedido p) {
        return p.subtotal().add(taxaServico(p)).add(p.taxaDoCanal());
    }
}