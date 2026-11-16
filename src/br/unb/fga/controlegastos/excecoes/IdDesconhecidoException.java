package excecoebr.unb.fga.controlegastos.excecoess;


public class IdDesconhecidoException extends ControleDeGastosException {
     private static final long serialVersionUID = 1L;
    public IdDesconhecidoException(String mensagem) {
        super(mensagem);
    }
}
