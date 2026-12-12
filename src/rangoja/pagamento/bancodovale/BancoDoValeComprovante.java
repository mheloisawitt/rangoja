package rangoja.pagamento.bancodovale;

import rangoja.pagamento.GeradorComprovante;
import rangoja.pagamento.ResultadoPagamento;

public class BancoDoValeComprovante implements GeradorComprovante {

    @Override
    public String gerar(String idPedido, ResultadoPagamento r) {
        return "===== BANCO DO VALE =====\n"
                + "Pedido:    " + idPedido + "\n"
                + "Valor:     R$ " + r.valor() + "\n"
                + "Transação: " + r.codigoTransacao() + "\n"
                + "=========================";
    }
}