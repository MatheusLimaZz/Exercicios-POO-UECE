package uece.poo;

public class BancoVetor {
    private final String nome;
    private final ContaBancaria[] contas;
    private int quantidade;

    public BancoVetor(String nome, int capacidade) {
        this.nome = nome;
        this.contas = new ContaBancaria[capacidade];
    }

    public String getNome() { return nome; }

    public boolean cadastrarConta(ContaBancaria c) {
        if (quantidade >= contas.length || procurarConta(c.getNumero()) != null) {
            return false;
        }
        contas[quantidade++] = c;
        return true;
    }

    public ContaBancaria procurarConta(String numero) {
        for (int i = 0; i < quantidade; i++) {
            if (contas[i].getNumero().equals(numero)) return contas[i];
        }
        return null;
    }

    public boolean transferir(String numOrigem, String numDestino, double valor) {
        ContaBancaria orig = procurarConta(numOrigem);
        ContaBancaria dest = procurarConta(numDestino);
        if (orig == null || dest == null || !orig.sacar(valor)) {
            return false;
        }
        dest.depositar(valor);
        return true;
    }
}
