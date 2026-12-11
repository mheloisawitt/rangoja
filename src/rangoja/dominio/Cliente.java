package rangoja.dominio;

public class Cliente {

    private final String nome;
    private String telefone;
    private String endereco;

    public Cliente(String nome, String telefone, String endereco) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do cliente não pode ser vazio");
        }
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    // ===== getters =====

    public String getNome() { return nome; }

    public String getTelefone() { return telefone; }

    public String getEndereco() { return endereco; }

    // ===== setters =====

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return nome + " (" + telefone + ")";
    }
}