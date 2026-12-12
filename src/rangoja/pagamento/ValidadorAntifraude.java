package rangoja.pagamento;

import java.math.BigDecimal;

public interface ValidadorAntifraude {
    boolean aprovar(String idPedido, BigDecimal valor);
}