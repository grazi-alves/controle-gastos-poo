package br.unb.fga.controlegastos.excecoes;

public class ControleDeGastosException extends Exception {
    private static final long serialVersionUID = 1L;

	public ControleDeGastosException(String mensagem) {
        super(mensagem);
    }
}