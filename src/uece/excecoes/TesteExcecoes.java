package uece.excecoes;

import uece.heranca_colecoes.Pessoa;
import uece.poo.ContaBancaria;

public class TesteExcecoes {
    public static void main(String[] args) {
        BancoComExcecoes b = new BancoComExcecoes();
        b.cadastrar(new ContaBancaria("Ana", "1", 100));
        try {
            b.sacar("1", 500);
        } catch (ContaInexistenteException | SaldoInsuficienteException e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        }

        AgendaComExcecoes ag = new AgendaComExcecoes();
        ag.adicionar(new Pessoa("Maria", "8590000"));
        try {
            ag.remover("Inexistente");
        } catch (ExcecaoElementoInexistente e) {
            System.out.println("Excecao esperada: " + e.getMessage());
        }
    }
}
