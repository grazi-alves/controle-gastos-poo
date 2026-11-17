package br.unb.fga.controlegastos.modelo;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Locale;

public interface OperacoesDeConta {
    void inserir(Transacao t) throws ControleDeGastosException;;
    void remover(int id) throws ControleDeGastosException;;
    BigDecimal getSaldo() throws ControleDeGastosException;;
    void imprimirExtrato() throws ControleDeGastosException;;
    void imprimirExtrato(Categoria c) throws ControleDeGastosException;;
    void imprimirExtrato(LocalDate de,LocalDate ate) throws ControleDeGastosException;;
    void atualizar(int id, Categoria categoria) throws ControleDeGastosException;;
    void atualizar(int id, BigDecimal valor) throws ControleDeGastosException;;
    void atualizar(int id, String nome,String descricao) throws ControleDeGastosException;;
}
