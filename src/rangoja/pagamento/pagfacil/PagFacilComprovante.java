package rangoja.pagamento.pagfacil;

import rangoja.pagamento.GeradorComprovante;
import rangoja.pagamento.ResultadoPagamento;

public class PagFacilComprovante implements GeradorComprovante {

    @Override
    public String gerar(String idPedido, ResultadoPagamento r) {
        return "[PagFácil] " + idPedido + " | R$ " + r.valor() + " | transação " + r.codigoTransacao();
    }
}