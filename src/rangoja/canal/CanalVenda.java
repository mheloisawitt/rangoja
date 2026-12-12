package rangoja.canal;

import rangoja.config.GeradorIdPedido;
import rangoja.dominio.Cliente;
import rangoja.dominio.Restaurante;
import rangoja.pedido.Pedido;

public abstract class CanalVenda {

    private final GeradorIdPedido gerador; 

    protected CanalVenda(GeradorIdPedido gerador) {
        if (gerador == null) {
            throw new IllegalArgumentException("Gerador de id é obrigatório");
        }
        this.gerador = gerador;
    }

    protected abstract Pedido criarPedido(String id, Cliente cliente, Restaurante restaurante);

    public final Pedido abrirPedido(Cliente cliente, Restaurante restaurante) {
        String id = gerador.proximoId();
        return criarPedido(id, cliente, restaurante);
    }
}