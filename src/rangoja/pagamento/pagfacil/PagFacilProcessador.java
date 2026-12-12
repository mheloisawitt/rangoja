package rangoja.pagamento.pagfacil;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

import rangoja.pagamento.ProcessadorPagamento;
import rangoja.pagamento.ResultadoPagamento;

public class PagFacilProcessador implements ProcessadorPagamento {

    private final AtomicLong contador = new AtomicLong(1);

    @Override
    public ResultadoPagamento processar(String idPedido, BigDecimal valor) {
        String codigo = "PF-" + contador.getAndIncrement(); // PF-1, PF-2...
        return new ResultadoPagamento(true, codigo, "PagFácil", valor);
    }
}