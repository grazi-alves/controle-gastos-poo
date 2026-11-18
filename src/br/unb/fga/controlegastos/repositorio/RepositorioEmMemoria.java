package br.unb.fga.controlegastos.repositorio;

import br.unb.fga.controlegastos.excecoes.IdDesconhecidoException;
import br.unb.fga.controlegastos.modelo.Transacao;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepositorioEmMemoria<T extends Transacao> implements RepositorioTransacoes<T> {
 private final List<T> elementos = new ArrayList<>();

 @Override
 public void adicionar(T t) {
  Objects.requireNonNull(t, "A transação não pode ser nula.");
  elementos.add(t);
 }

 @Override
 public T buscarPorId(int id) throws IdDesconhecidoException {
  for (T t : elementos) {
   if (t.getId() == id) {
    return t;
   }
  }
  throw new IdDesconhecidoException("Transação " + id + " não encontrada.");
 }

 @Override
 public void removerPorId(int id) throws IdDesconhecidoException {
  T t = buscarPorId(id);
  elementos.remove(t);
 }

 @Override
 public List<T> listarTodos() {
  return new ArrayList<>(elementos);   // cópia: quem chama não altera a lista interna
 }
 @Override
 public boolean existe(int id) {
  for (T t : elementos) {
   if (t.getId() == id) {
    return true;
   }
  }
  return false;
 }
}