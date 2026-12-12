package rangoja.dominio;

public class Entregador {

    private final long codigo;
    private final String nome;

    public Entregador(long codigo, String nome) {
        if (codigo <= 0) {
            throw new IllegalArgumentException("Código do entregador deve ser maior que zero");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do entregador não pode ser vazio");
        }
        this.codigo = codigo;
        this.nome = nome;
    }

    // ===== getters =====

    public long getCodigo() { return codigo; }

    public String getNome() { return nome; }

    // ===== setters =====

    public void setNome(String nome) {
        nome = nome;  //verificar depois, tirei o this para tirar o erro de "nome" não ser usado
    }

    @Override
    public String toString() {
        return "Entregador #" + codigo + " - " + nome;
    }
}