package rangoja.pagamento.pagfacil;

import java.math.BigDecimal;

import rangoja.pagamento.ValidadorAntifraude;

public class PagFacilAntifraude implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = new BigDecimal("300.00");

    @Override
    public boolean aprovar(String idPedido, BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }
}