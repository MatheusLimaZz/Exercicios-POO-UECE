package uece.polimorfismo;

public class CalculadoraMemoria {
    private double resultado = 0.0;

    public double getResultado() { return resultado; }
    public void limpar() { resultado = 0.0; }
    public double adicionar(double v) { resultado += v; return resultado; }
    public double subtrair(double v) { resultado -= v; return resultado; }
    public double multiplicar(double v) { resultado *= v; return resultado; }
    public double dividir(double v) {
        if (v == 0.0) throw new ArithmeticException("Divisao por zero");
        resultado /= v;
        return resultado;
    }
}
