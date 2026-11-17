package br.unb.fga.controlegastos.excecoes;

public class ValorInvalidoException extends ControleDeGastosException {
	public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}