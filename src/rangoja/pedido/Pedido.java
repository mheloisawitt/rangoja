package rangoja.pedido;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import rangoja.dominio.Cliente;
import rangoja.dominio.ItemCardapio;
import rangoja.dominio.ItemPedido;
import rangoja.dominio.Restaurante;

public abstract class Pedido {

    private final String id;
    private final Cliente cliente;
    private final Restaurante restaurante;
    private final List<ItemPedido> itens = new ArrayList<>();

    protected Pedido(String id, Cliente cliente, Restaurante restaurante) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id do pedido não pode ser vazio");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("Pedido precisa de um cliente");
        }
        if (restaurante == null) {
            throw new IllegalArgumentException("Pedido precisa de um restaurante");
        }
        this.id = id;
        this.cliente = cliente;
        this.restaurante = restaurante;
    }

    // ===== itens =====

    public void adicionarItem(ItemCardapio item, int quantidade) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }
        if (!restaurante.possuiItem(item)) {
            throw new IllegalArgumentException("Item não pertence ao restaurante: " + item.getNome());
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    public BigDecimal subtotal() {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemPedido i : itens) {
            soma = soma.add(i.subtotal());
        }
        return soma;
    }

    // ===== o que cada canal define =====

    public abstract String canal();

    public abstract boolean temEntrega();

    public abstract BigDecimal taxaDoCanal();

    // ===== getters =====

    public String getId() { return id; }

    public Cliente getCliente() { return cliente; }

    public Restaurante getRestaurante() { return restaurante; }

    public List<ItemPedido> getItens() {
        return List.copyOf(itens);
    }

    @Override
    public String toString() {
        return id + " [" + canal() + "] " + cliente.getNome() + " - " + itens.size()
                + " item(ns) - subtotal R$ " + subtotal();
    }
}