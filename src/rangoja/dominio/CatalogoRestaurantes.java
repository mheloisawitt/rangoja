package rangoja.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CatalogoRestaurantes {

    private final List<Restaurante> restaurantes = new ArrayList<>();

    public void cadastrar(Restaurante r) {
        if (r == null) {
            throw new IllegalArgumentException("Restaurante não pode ser nulo");
        }
        if (buscarPorNome(r.getNome()).isPresent()) {
            throw new IllegalArgumentException(
                    "Já existe um restaurante com o nome \"" + r.getNome() + "\"");
        }
        restaurantes.add(r);
    }

    public Optional<Restaurante> buscarPorNome(String nome) {
        for (Restaurante r : restaurantes) {
            if (r.getNome().equalsIgnoreCase(nome)) {
                return Optional.of(r);
            }
        }
        return Optional.empty();
    }

    public List<Restaurante> listarTodos() {
        return List.copyOf(restaurantes);
    }

    @Override
    public String toString() {
        return "Catálogo com " + restaurantes.size() + " restaurante(s)";
    }
}