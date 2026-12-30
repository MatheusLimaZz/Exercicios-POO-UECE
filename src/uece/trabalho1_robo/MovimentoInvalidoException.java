package uece.trabalho1_robo;

public class MovimentoInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;
    public MovimentoInvalidoException(String movimento) {
        super("Movimento invalido: " + movimento);
    }
}
