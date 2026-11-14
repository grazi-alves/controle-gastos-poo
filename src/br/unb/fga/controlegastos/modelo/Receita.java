package br.unb.fga.controlegastos.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.unb.fga.controlegastos.excecoes.*;

public class Receita extends Transacao {

    // Construtor principal
    public Receita(String nome, String descricao, BigDecimal valor, LocalDate data, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, data, categoria, TipoTransacao.RECEITA);
    }

    // Sobrecarga de construtor (sem data -> assume a data atual)
    public Receita(String nome, String descricao, BigDecimal valor, Categoria categoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {
        super(nome, descricao, valor, categoria, TipoTransacao.RECEITA);
    }

    // Polimorfismo de sobrescrita: receita retorna valor positivo (soma no saldo)
    @Override
    public BigDecimal efeitoNoSaldo() {
        return this.valor;
    }

    @Override
    protected String getTipoTexto() {
        return "RECEITA";
    }
}