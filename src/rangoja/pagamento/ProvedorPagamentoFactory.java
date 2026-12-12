package rangoja.pagamento;

public interface ProvedorPagamentoFactory {
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarGeradorComprovante();
    ValidadorAntifraude criarValidadorAntifraude();
}