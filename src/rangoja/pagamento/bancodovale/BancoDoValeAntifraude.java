package rangoja.pagamento.bancodovale;

import java.math.BigDecimal;

import rangoja.pagamento.ValidadorAntifraude;

public class BancoDoValeAntifraude implements ValidadorAntifraude {

    private static final BigDecimal LIMITE = new BigDecimal("1000.00");

    @Override
    public boolean aprovar(String idPedido, BigDecimal valor) {
        return valor.compareTo(LIMITE) <= 0;
    }
}