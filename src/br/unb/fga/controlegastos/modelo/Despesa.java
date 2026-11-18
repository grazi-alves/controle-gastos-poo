package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;

public class Despesa extends Transacao {

    // Construtor principal
    public Despesa(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws ControleDeGastosException {
        super(nome, descricao, valor, data, categoria, TipoTransacao.DESPESA);
    }

    // Sobrecarga de construtor (sem data -> assume a data atual)
    public Despesa(String nome, String descricao, BigDecimal valor, Categoria categoria)
            throws ControleDeGastosException {
        super(nome, descricao, valor, categoria, TipoTransacao.DESPESA);
    }

    // Polimorfismo de sobrescrita: despesa retorna valor negativo (subtrai do saldo)
    @Override
    protected BigDecimal aplicarSinal(BigDecimal valor) {
        return valor.negate();
    }
}