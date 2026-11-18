package br.unb.fga.controlegastos.repositorio;

import br.unb.fga.controlegastos.excecoes.IdDesconhecidoException;
import br.unb.fga.controlegastos.modelo.Transacao;

import java.util.List;

public interface RepositorioTransacoes <T extends Transacao> {
    void adicionar(T t);
    T buscarPorId(int id) throws IdDesconhecidoException;
    void removerPorId(int id) throws IdDesconhecidoException;
    List<T> listarTodos();
    boolean existe(int id);
}
