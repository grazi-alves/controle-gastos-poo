package br.unb.fga.controlegastos.excecoes;

public class NomeInvalidoOuNuloException extends ControleDeGastosException {
	public NomeInvalidoOuNuloException(String mensagem)
    {
        super(mensagem);
    }
}