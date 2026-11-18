package br.unb.fga.controlegastos.util;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class FormatadorMoeda {
    // locale [e definido uma vez só
    private static final Locale PT_BR = Locale.forLanguageTag("pt-BR");

    // classe utilitária: ninguém precisa criar objeto dela
    private FormatadorMoeda() {
    }

    public static String formatar(BigDecimal valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(PT_BR);
        return nf.format(valor);
    }
    // Sobrecarga: mostra o sinal também nos positivos (+R$ 3.500,00 / -R$ 180,50)
    public static String formatarComSinal(BigDecimal valor) {
        return valor.signum() > 0 ? "+" + formatar(valor) : formatar(valor);
    }
}