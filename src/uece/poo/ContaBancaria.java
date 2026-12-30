package uece.poo;

public class ContaBancaria {
    protected String titular;
    protected String numero;
    protected double saldo;

    public ContaBancaria(String titular, String numero, double saldo) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = Math.max(0.0, saldo);
    }

    public ContaBancaria(String titular, String numero) {
        this(titular, numero, 0.0);
    }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }
    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }

    public void depositar(double valor) {
        if (valor > 0) saldo += valor;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo - valor >= 0) {
            saldo -= valor;
            return true;
        }
        return false;
    }
}
