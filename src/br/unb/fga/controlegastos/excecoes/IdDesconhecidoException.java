package br.unb.fga.controlegastos.excecoes;



public class IdDesconhecidoException extends ControleDeGastosException {
    public IdDesconhecidoException(String mensagem) {
        super(mensagem);
    }
}
