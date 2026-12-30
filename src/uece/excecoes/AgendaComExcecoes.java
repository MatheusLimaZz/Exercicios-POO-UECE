package uece.excecoes;

import java.util.ArrayList;
import java.util.List;
import uece.heranca_colecoes.Pessoa;

public class AgendaComExcecoes {
    private final List<Pessoa> contatos = new ArrayList<>();

    public void adicionar(Pessoa p) { contatos.add(p); }

    public Pessoa buscar(String nome) throws ExcecaoElementoInexistente {
        for (Pessoa p : contatos) {
            if (p.getNome().equalsIgnoreCase(nome)) return p;
        }
        throw new ExcecaoElementoInexistente(nome);
    }

    public void remover(String nome) throws ExcecaoElementoInexistente {
        Pessoa p = buscar(nome);
        contatos.remove(p);
    }
}
