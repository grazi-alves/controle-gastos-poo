package br.unb.fga.controlegastos.excecoes;

public class TransacaoJaRegistradaException extends ControleDeGastosException {
    public TransacaoJaRegistradaException(String message) {
        super(message);
    }
}
