package rangoja.pedido;

import java.math.BigDecimal;

import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;

public class PedidoAplicativo extends Pedido {

    private static final BigDecimal TAXA_ENTREGA = new BigDecimal("6.00");

    public PedidoAplicativo(String id, Cliente cliente, Restaurante restaurante) {
        super(id, cliente, restaurante);
    }

    @Override public String canal() { return "APLICATIVO"; }

    @Override public boolean temEntrega() { return true; }

    @Override public BigDecimal taxaDoCanal() { return TAXA_ENTREGA; }
}