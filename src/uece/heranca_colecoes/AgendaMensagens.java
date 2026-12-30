package uece.heranca_colecoes;

import java.util.ArrayList;
import java.util.List;

public class AgendaMensagens {
    private final List<Pessoa> contatosGerais = new ArrayList<>();
    private final List<ContatoTrabalho> contatosTrabalho = new ArrayList<>();
    private final List<ContatoInfancia> contatosInfancia = new ArrayList<>();
    private final List<Mensagem> mensagens = new ArrayList<>();

    public void adicionarGeral(Pessoa p, boolean substituirSeExistir) {
        for (int i = 0; i < contatosGerais.size(); i++) {
            if (contatosGerais.get(i).getNome().equalsIgnoreCase(p.getNome())) {
                if (substituirSeExistir) contatosGerais.set(i, p);
                return;
            }
        }
        contatosGerais.add(p);
    }

    public void adicionarTrabalho(ContatoTrabalho ct) { contatosTrabalho.add(ct); }
    public void adicionarInfancia(ContatoInfancia ci) { contatosInfancia.add(ci); }

    public Pessoa procurarPorNomeOuTelefone(String termo) {
        for (Pessoa p : listarPorTipo("todos")) {
            if (p.getNome().equalsIgnoreCase(termo) || p.getTelefone().equals(termo)) {
                return p;
            }
        }
        return null;
    }

    public boolean alterarTelefone(String nome, String novoTelefone) {
        Pessoa p = procurarPorNomeOuTelefone(nome);
        if (p == null) return false;
        p.setTelefone(novoTelefone);
        return true;
    }

    public boolean removerPorNome(String nome) {
        return contatosGerais.removeIf(p -> p.getNome().equalsIgnoreCase(nome))
            | contatosTrabalho.removeIf(p -> p.getNome().equalsIgnoreCase(nome))
            | contatosInfancia.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }

    public List<Pessoa> listarPorTipo(String tipo) {
        List<Pessoa> res = new ArrayList<>();
        String t = tipo.toLowerCase();
        if (t.equals("geral") || t.equals("todos")) res.addAll(contatosGerais);
        if (t.equals("trabalho") || t.equals("todos")) res.addAll(contatosTrabalho);
        if (t.equals("infancia") || t.equals("todos")) res.addAll(contatosInfancia);
        return res;
    }

    public List<ContatoTrabalho> listarPorSetor(String setor) {
        List<ContatoTrabalho> res = new ArrayList<>();
        for (ContatoTrabalho ct : contatosTrabalho) {
            if (ct.getSetor().equalsIgnoreCase(setor)) res.add(ct);
        }
        return res;
    }

    public boolean enviarMensagem(String telefone, String texto) {
        Pessoa dest = procurarPorNomeOuTelefone(telefone);
        if (dest == null) return false;
        mensagens.add(new Mensagem(dest, texto));
        return true;
    }

    public List<Mensagem> getMensagens() { return new ArrayList<>(mensagens); }

    public List<Mensagem> getMensagensPara(String nomeOuTelefone) {
        List<Mensagem> res = new ArrayList<>();
        for (Mensagem m : mensagens) {
            if (m.getDestinatario().getNome().equalsIgnoreCase(nomeOuTelefone)
                || m.getDestinatario().getTelefone().equals(nomeOuTelefone)) {
                res.add(m);
            }
        }
        return res;
    }
}
