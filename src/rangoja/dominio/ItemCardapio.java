package rangoja.dominio;

import java.math.BigDecimal;

public class ItemCardapio {

    private final String nome;
    private String descricao;
    private BigDecimal preco;
    private final Categoria categoria;
    private int tempoPreparoMin;

    public ItemCardapio(String nome, String descricao, BigDecimal preco,
                        Categoria categoria, int tempoPreparoMin) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do item não pode ser vazio");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria é obrigatória");
        }
        validarPreco(preco);
        validarTempo(tempoPreparoMin);

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.tempoPreparoMin = tempoPreparoMin;
    }

    // ===== validações =====

    private static void validarPreco(BigDecimal preco) {
        if (preco == null || preco.signum() <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }
    }

    private static void validarTempo(int tempo) {
        if (tempo <= 0) {
            throw new IllegalArgumentException("Tempo de preparo deve ser maior que zero");
        }
    }

    // ===== getters =====

    public String getNome() { return nome; }

    public String getDescricao() { return descricao; }

    public BigDecimal getPreco() { return preco; }

    public Categoria getCategoria() { return categoria; }

    public int getTempoPreparoMin() { return tempoPreparoMin; }

    // ===== setters =====

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setPreco(BigDecimal preco) {
        validarPreco(preco);
        this.preco = preco;
    }

    public void setTempoPreparoMin(int tempoPreparoMin) {
        validarTempo(tempoPreparoMin);
        this.tempoPreparoMin = tempoPreparoMin;
    }

    @Override
    public String toString() {
        return nome + " (" + categoria + ") - R$ " + preco + " - " + tempoPreparoMin + " min";
    }
}