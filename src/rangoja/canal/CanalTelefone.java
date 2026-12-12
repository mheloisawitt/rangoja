package rangoja.canal;

import rangoja.config.GeradorIdPedido;
import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;
import rangoja.pedido.Pedido;
import rangoja.pedido.PedidoTelefone;

public class CanalTelefone extends CanalVenda {

    public CanalTelefone(GeradorIdPedido gerador) { super(gerador); }

    @Override
    protected Pedido criarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoTelefone(id, cliente, restaurante);
    }
}