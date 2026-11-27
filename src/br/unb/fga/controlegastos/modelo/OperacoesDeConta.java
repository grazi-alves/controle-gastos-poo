package br.unb.fga.controlegastos.modelo;

import br.unb.fga.controlegastos.excecoes.ControleDeGastosException;
import br.unb.fga.controlegastos.excecoes.DataInvalidaException;
import br.unb.fga.controlegastos.excecoes.IdDesconhecidoException;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface OperacoesDeConta {
    void inserir(Transacao t) throws ControleDeGastosException;
    void remover(int id) throws ControleDeGastosException;
    void atualizar(int id, Categoria categoria) throws ControleDeGastosException;
    void atualizar(int id, BigDecimal valor) throws ControleDeGastosException;
    void atualizar(int id, String nome, String descricao) throws ControleDeGastosException;
    BigDecimal getSaldo();
    // Extratos: devolvem o texto pronto; quem chama decide onde mostrar
    String extrato();
    String extrato(Categoria c);
    String extrato(LocalDate de, LocalDate ate) throws DataInvalidaException;
    String detalhar(int id) throws IdDesconhecidoException;
    Pessoa getTitular();
    TipoTransacao tipoDe(int id) throws IdDesconhecidoException;
}