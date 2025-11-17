package br.icev.vendas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class UtilDinheiro {
    private UtilDinheiro() {}
    public static BigDecimal arredondar2(BigDecimal valor) {
        if (valor == null) return null;
        return valor.setScale(2, RoundingMode.HALF_EVEN);
    }
}
