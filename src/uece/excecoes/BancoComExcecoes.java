package uece.excecoes;

import java.util.HashMap;
import java.util.Map;
import uece.poo.ContaBancaria;

public class BancoComExcecoes {
    private final Map<String, ContaBancaria> contas = new HashMap<>();

    public void cadastrar(ContaBancaria c) { contas.put(c.getNumero(), c); }

    public ContaBancaria buscar(String numero) throws ContaInexistenteException {
        ContaBancaria c = contas.get(numero);
        if (c == null) throw new ContaInexistenteException(numero);
        return c;
    }

    public void sacar(String numero, double valor)
            throws ContaInexistenteException, SaldoInsuficienteException {
        ContaBancaria c = buscar(numero);
        if (!c.sacar(valor)) {
            throw new SaldoInsuficienteException(c.getSaldo(), valor);
        }
    }
}
