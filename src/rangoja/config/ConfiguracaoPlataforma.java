package rangoja.config;

import java.math.BigDecimal;

public final class ConfiguracaoPlataforma implements Configuracao {

    private static final ConfiguracaoPlataforma INSTANCIA = new ConfiguracaoPlataforma();

    private volatile BigDecimal taxaServicoPercentual = new BigDecimal("5.0");
    private volatile double raioMaximoKm = 10.0;

    private ConfiguracaoPlataforma() { }

    public static ConfiguracaoPlataforma getInstance() {
        return INSTANCIA;
    }

    @Override
    public BigDecimal taxaServicoPercentual() { return taxaServicoPercentual; }

    @Override
    public double raioMaximoKm() { return raioMaximoKm; }

    public void setTaxaServicoPercentual(BigDecimal nova) {
        if (nova == null || nova.signum() < 0) {
            throw new IllegalArgumentException("Taxa inválida");
        }
        this.taxaServicoPercentual = nova;
    }

    public void setRaioMaximoKm(double novo) {
        if (novo <= 0) {
            throw new IllegalArgumentException("Raio inválido");
        }
        this.raioMaximoKm = novo;
    }

    @Override
    public String toString() {
        return "Taxa de serviço: " + taxaServicoPercentual + "% | Raio máximo: " + raioMaximoKm + " km";
    }
}