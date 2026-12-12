package rangoja.pagamento.pagfacil;

import rangoja.pagamento.GeradorComprovante;
import rangoja.pagamento.ProcessadorPagamento;
import rangoja.pagamento.ProvedorPagamentoFactory;
import rangoja.pagamento.ValidadorAntifraude;

public class PagFacilFactory implements ProvedorPagamentoFactory {

    @Override public ProcessadorPagamento criarProcessador() { return new PagFacilProcessador(); }

    @Override public GeradorComprovante criarGeradorComprovante() { return new PagFacilComprovante(); }

    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new PagFacilAntifraude(); }
}