package br.unb.fga.controlegastos.util;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class FormatadorMoeda {
    // locale e definido uma vez só
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");
    private static final String PADRAO_VALOR = "-?(\\d{1,3}(\\.\\d{3})+|\\d+)(,\\d{1,2})?";

    // classe utilitária: ninguém precisa criar objeto dela
    private FormatadorMoeda() {
    }

    public static String formatar(BigDecimal valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(PT_BR);
        return nf.format(valor).replace('\u00A0',' ');
    }
    //  mostra o sinal também nos positivos (+R$ 3.500,00 / -R$ 180,50)
    public static String formatarComSinal(BigDecimal valor) {
        return valor.signum() > 0 ? "+" + formatar(valor) : formatar(valor);
    }
    public static BigDecimal paraValor(String texto) throws NumberFormatException {
        String limpo = texto.trim();
        if (!limpo.matches(PADRAO_VALOR)) {
            throw new NumberFormatException("Valor fora do padrão brasileiro: " + texto);
        }
        return new BigDecimal(limpo.replace(".", "").replace(',', '.'));
    }
}