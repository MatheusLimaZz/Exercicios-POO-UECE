package uece.poo;

public class Comparavel {
    private final int valor;

    public Comparavel(int valor) { this.valor = valor; }

    public boolean eMaiorOuIgual(int outro) { return valor >= outro; }
    public boolean eMenorOuIgual(int outro) { return valor <= outro; }
    public boolean eDiferenteDe(int outro) { return valor != outro; }
}
