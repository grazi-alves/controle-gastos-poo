package br.unb.fga.controlegastos.excecoes;

public class ValorInvalidoException extends ControleDeGastosException {
    private static final long serialVersionUID = 1L;

	public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}