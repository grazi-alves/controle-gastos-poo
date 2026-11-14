package br.unb.fga.controlegastos.excecoes;

public class CategoriaNaoDefinidaException extends ControleDeGastosException {
    private static final long serialVersionUID = 1L;

	public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}