package rangoja.canal;

import rangoja.config.GeradorIdPedido;
import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;
import rangoja.pedido.Pedido;
import rangoja.pedido.PedidoAplicativo;

public class CanalAplicativo extends CanalVenda {

    public CanalAplicativo(GeradorIdPedido gerador) { super(gerador); }

    @Override
    protected Pedido criarPedido(String id, Cliente cliente, Restaurante restaurante) {
        return new PedidoAplicativo(id, cliente, restaurante);
    }
}