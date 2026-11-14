package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.unb.fga.controlegastos.excecoes.*;

public class Despesa extends Transacao {

    // Construtor principal
    public Despesa(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria, TipoTransacao.DESPESA);
    }

    // Sobrecarga de construtor (sem data -> assume a data atual)
    public Despesa(String nome, String descricao, BigDecimal valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, categoria, TipoTransacao.DESPESA);
    }

    // Polimorfismo de sobrescrita: despesa retorna valor negativo (subtrai do saldo)
    @Override
    public BigDecimal efeitoNoSaldo() {
        return this.valor.negate();
    }

    @Override
    protected String getTipoTexto() {
        return "DESPESA";
    }
}