package rangoja.pedido;

import java.math.BigDecimal;

import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;

public class PedidoTelefone extends Pedido {

    private static final BigDecimal TAXA_ATENDIMENTO = new BigDecimal("2.50");

    public PedidoTelefone(String id, Cliente cliente, Restaurante restaurante) {
        super(id, cliente, restaurante);
    }

    @Override public String canal() { return "TELEFONE"; }

    @Override public boolean temEntrega() { return true; }

    @Override public BigDecimal taxaDoCanal() { return TAXA_ATENDIMENTO; }
}