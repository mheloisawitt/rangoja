package rangoja.pagamento;

import java.math.BigDecimal;

public interface ProcessadorPagamento {
    ResultadoPagamento processar(String idPedido, BigDecimal valor);
}