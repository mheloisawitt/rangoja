package rangoja.pagamento;

public interface GeradorComprovante {
    String gerar(String idPedido, ResultadoPagamento resultado);
}