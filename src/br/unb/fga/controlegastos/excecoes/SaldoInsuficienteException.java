package br.unb.fga.controlegastos.excecoes;

public class SaldoInsuficienteException extends ControleDeGastosException {
    private static final long serialVersionUID = 1L;

	public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}