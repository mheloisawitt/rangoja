package rangoja.pedido;

import java.math.BigDecimal;

import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;

public class PedidoBalcao extends Pedido {

    public PedidoBalcao(String id, Cliente cliente, Restaurante restaurante) {
        super(id, cliente, restaurante);
    }

    @Override public String canal() { return "BALCÃO"; }

    @Override public boolean temEntrega() { return false; }

    @Override public BigDecimal taxaDoCanal() { return BigDecimal.ZERO; }
}