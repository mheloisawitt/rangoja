package rangoja.pagamento;

import java.math.BigDecimal;

public record ResultadoPagamento(boolean aprovado, String codigoTransacao,String provedor, BigDecimal valor) { }