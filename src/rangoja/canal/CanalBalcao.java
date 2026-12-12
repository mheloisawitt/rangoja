package rangoja.canal;

import rangoja.config.GeradorIdPedido;
import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;
import rangoja.pedido.Pedido;
import rangoja.pedido.PedidoBalcao;

public class CanalBalcao extends CanalVenda {

    public CanalBalcao(GeradorIdPedido gerador) { super(gerador); }

    @Override
    protected Pedido criarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoBalcao(id, cliente, restaurante);
    }
}