package uece.excecoes;

public class SaldoInsuficienteException extends Exception {
    private static final long serialVersionUID = 1L;
    public SaldoInsuficienteException(double saldoAtual, double valorSolicitado) {
        super(String.format("Saldo insuficiente: saldo=%.2f, saque=%.2f", saldoAtual, valorSolicitado));
    }
}
