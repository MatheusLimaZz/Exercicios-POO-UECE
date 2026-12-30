package uece.heranca_colecoes;

public class ContatoInfancia extends Pessoa {
    private int idade;

    public ContatoInfancia(String nome, String telefone, int idade) {
        super(nome, telefone);
        this.idade = idade;
    }

    public int getIdade() { return idade; }

    @Override
    public String mostrarDados() {
        return super.mostrarDados() + " | Idade: " + idade;
    }
}
