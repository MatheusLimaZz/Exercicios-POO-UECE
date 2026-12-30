package uece.heranca_colecoes;

import uece.poo.ContaBancaria;

public class ContaCorrente extends ContaBancaria {
    private double limite;

    public ContaCorrente(String titular, String numero, double saldo, double limite) {
        super(titular, numero, saldo);
        this.limite = limite;
    }

    public double getLimite() { return limite; }

    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && (saldo + limite) - valor >= 0) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void debitarAnuidade() {
        saldo -= 50.0;
    }
}
