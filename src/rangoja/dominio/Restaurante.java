package rangoja.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Restaurante {

    private final String nome;
    private String cidade;
    private final List<ItemCardapio> cardapio = new ArrayList<>();

    public Restaurante(String nome, String cidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do restaurante não pode ser vazio");
        }
        this.nome = nome;
        this.cidade = cidade;
    }

    // ===== getters =====

    public String getNome() { return nome; }

    public String getCidade() { return cidade; }

    public List<ItemCardapio> getCardapio() {
        return List.copyOf(cardapio); // cópia: ninguém altera o cardápio por fora
    }

    // ===== setter =====

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    // ===== métodos do cardápio =====

    public void adicionarItem(ItemCardapio item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }
        if (buscarItem(item.getNome()).isPresent()) {
            throw new IllegalArgumentException(
                    "Já existe um item com o nome \"" + item.getNome() + "\" no cardápio de " + nome);
        }
        cardapio.add(item);
    }

    public Optional<ItemCardapio> buscarItem(String nome) {
        for (ItemCardapio item : cardapio) {
            if (item.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    public boolean possuiItem(ItemCardapio item) {
        return cardapio.contains(item);
    }

    @Override
    public String toString() {
        return nome + " (" + cidade + ") - " + cardapio.size() + " itens no cardápio";
    }
}