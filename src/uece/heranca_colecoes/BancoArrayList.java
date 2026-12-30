package uece.heranca_colecoes;

import java.util.ArrayList;
import java.util.List;
import uece.poo.ContaBancaria;

/*
 * Resposta a pergunta do slide ArrayList (p. 7):
 * Ao substituir o vetor por ArrayList mantendo a mesma assinatura publica de
 * metodos, nao foi necessario alterar ContaBancaria nem a logica do Main.
 */
public class BancoArrayList {
    private final String nome;
    private final List<ContaBancaria> contas = new ArrayList<>();

    public BancoArrayList(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public boolean cadastrarConta(ContaBancaria c) {
        if (procurarConta(c.getNumero()) != null) return false;
        contas.add(c);
        return true;
    }

    public ContaBancaria procurarConta(String numero) {
        for (ContaBancaria c : contas) {
            if (c.getNumero().equals(numero)) return c;
        }
        return null;
    }

    public boolean transferir(String numOrigem, String numDestino, double valor) {
        ContaBancaria orig = procurarConta(numOrigem);
        ContaBancaria dest = procurarConta(numDestino);
        if (orig == null || dest == null || !orig.sacar(valor)) return false;
        dest.depositar(valor);
        return true;
    }

    public int totalContas() { return contas.size(); }
}
