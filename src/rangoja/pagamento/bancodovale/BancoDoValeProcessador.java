package rangoja.pagamento.bancodovale;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

import rangoja.pagamento.ProcessadorPagamento;
import rangoja.pagamento.ResultadoPagamento;

public class BancoDoValeProcessador implements ProcessadorPagamento {

    private final AtomicLong contador = new AtomicLong(1);

    @Override
    public ResultadoPagamento processar(String idPedido, BigDecimal valor) {
        String codigo = String.format("BV-%04d", contador.getAndIncrement()); // BV-0001
        return new ResultadoPagamento(true, codigo, "Banco do Vale", valor);
    }
}