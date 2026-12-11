package rangoja.dominio;

import java.math.BigDecimal;

public class ItemPedido {

    private final ItemCardapio item;
    private final int quantidade;

    public ItemPedido(ItemCardapio item, int quantidade) {
        if (item == null) {
            throw new IllegalArgumentException("Item do pedido não pode ser nulo");
        }
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser maior que zero");
        }
        this.item = item;
        this.quantidade = quantidade;
    }

    // ===== getters =====

    public ItemCardapio getItem() { return item; }

    public int getQuantidade() { return quantidade; }

    // ===== cálculo =====

    public BigDecimal subtotal() {
        return item.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    @Override
    public String toString() {
        return quantidade + "x " + item.getNome() + " = R$ " + subtotal();
    }
}