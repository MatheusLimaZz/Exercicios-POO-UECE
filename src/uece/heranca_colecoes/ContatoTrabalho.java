package uece.heranca_colecoes;

public class ContatoTrabalho extends Pessoa {
    private String setor;

    public ContatoTrabalho(String nome, String telefone, String setor) {
        super(nome, telefone);
        this.setor = setor;
    }

    public String getSetor() { return setor; }

    @Override
    public String mostrarDados() {
        return super.mostrarDados() + " | Setor: " + setor;
    }
}
