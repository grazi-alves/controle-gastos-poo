package br.unb.fga.controlegastos.excecoes;

public class NomeInvalidoOuNuloException extends ControleDeGastosException {
    private static final long serialVersionUID = 1L;

	public NomeInvalidoOuNuloException(String mensagem) {
        super(mensagem);
    }
}