package uece.heranca_colecoes;

public class Pessoa {
    private String nome;
    private String telefone;

    public Pessoa(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String mostrarDados() {
        return String.format("Nome: %s | Telefone: %s", nome, telefone);
    }
}
