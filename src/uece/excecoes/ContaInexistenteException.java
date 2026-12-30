package uece.excecoes;

public class ContaInexistenteException extends Exception {
    private static final long serialVersionUID = 1L;
    public ContaInexistenteException(String numero) {
        super("Conta nao encontrada: " + numero);
    }
}
