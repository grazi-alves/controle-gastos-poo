package br.unb.fga.controlegastos.excecoes;

public class SaldoInsuficienteException extends ControleDeGastosException {


	public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}