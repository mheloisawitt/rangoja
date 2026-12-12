package rangoja.pagamento;

import java.math.BigDecimal;

import rangoja.pedido.Pedido;

public class ServicoPagamento {

    private final ProcessadorPagamento processador;
    private final GeradorComprovante comprovante;
    private final ValidadorAntifraude antifraude;

    public ServicoPagamento(ProvedorPagamentoFactory fabrica) {
        if (fabrica == null) {
            throw new IllegalArgumentException("Fábrica de pagamento é obrigatória");
        }
        this.processador = fabrica.criarProcessador();
        this.comprovante = fabrica.criarGeradorComprovante();
        this.antifraude = fabrica.criarValidadorAntifraude();
    }

    public ResultadoPagamento pagar(Pedido pedido, BigDecimal valor) {
        if (!antifraude.aprovar(pedido.getId(), valor)) {
            return new ResultadoPagamento(false, null, null, valor);
        }
        return processador.processar(pedido.getId(), valor);
    }

    public String emitirComprovante(Pedido pedido, ResultadoPagamento resultado) {
        return comprovante.gerar(pedido.getId(), resultado);
    }
}
