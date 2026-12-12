package rangoja.pagamento.bancodovale;

import rangoja.pagamento.GeradorComprovante;
import rangoja.pagamento.ProcessadorPagamento;
import rangoja.pagamento.ProvedorPagamentoFactory;
import rangoja.pagamento.ValidadorAntifraude;

public class BancoDoValeFactory implements ProvedorPagamentoFactory {

    @Override public ProcessadorPagamento criarProcessador() { return new BancoDoValeProcessador(); }

    @Override public GeradorComprovante criarGeradorComprovante() { return new BancoDoValeComprovante(); }

    @Override public ValidadorAntifraude criarValidadorAntifraude() { return new BancoDoValeAntifraude(); }
}