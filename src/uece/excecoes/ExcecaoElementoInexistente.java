package uece.excecoes;

public class ExcecaoElementoInexistente extends Exception {
    private static final long serialVersionUID = 1L;
    public ExcecaoElementoInexistente(String nome) {
        super("Elemento inexistente na agenda: " + nome);
    }
}
