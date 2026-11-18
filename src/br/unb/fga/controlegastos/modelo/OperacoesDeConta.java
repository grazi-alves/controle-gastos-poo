package br.unb.fga.controlegastos.modelo;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;
import br.unb.fga.controlegastos.excecoes.DataInvalidaException;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface OperacoesDeConta {
    void inserir(Transacao t) throws ControleDeGastosException;
    void remover(int id) throws ControleDeGastosException;
    void atualizar(int id, Categoria categoria) throws ControleDeGastosException;
    void atualizar(int id, BigDecimal valor) throws ControleDeGastosException;
    void atualizar(int id, String nome, String descricao) throws ControleDeGastosException;
    BigDecimal getSaldo() throws ControleDeGastosException;
    // Extratos: devolvem o texto pronto; quem chama decide onde mostrar
    String extrato() throws ControleDeGastosException;
    String extrato(Categoria c) throws ControleDeGastosException;
    String extrato(LocalDate de, LocalDate ate) throws DataInvalidaException;
}