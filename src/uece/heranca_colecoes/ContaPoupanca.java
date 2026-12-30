package uece.heranca_colecoes;

import uece.poo.ContaBancaria;

public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento; /* percentual, ex.: 5.0 para 5% */

    public ContaPoupanca(String titular, String numero, double saldo, double taxaRendimento) {
        super(titular, numero, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() { return taxaRendimento; }

    public void render() {
        saldo += saldo * (taxaRendimento / 100.0);
    }
}
