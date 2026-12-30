package uece.trabalho3_biblioteca;

public class UsuarioBiblioteca {
    public enum Tipo { ALUNO, PROFESSOR }

    private final String matricula;
    private String nome;
    private Tipo tipo;

    public UsuarioBiblioteca(String matricula, String nome, Tipo tipo) {
        this.matricula = matricula;
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Tipo getTipo() { return tipo; }
    public void setTipo(Tipo tipo) { this.tipo = tipo; }

    public int getLimiteEmprestimos() {
        return (tipo == Tipo.PROFESSOR) ? 3 : 2;
    }

    public double getMultaDiaria() {
        return (tipo == Tipo.PROFESSOR) ? 0.80 : 0.50;
    }

    public String serialize() {
        return String.join("|", matricula, nome, tipo.name());
    }

    public static UsuarioBiblioteca deserialize(String line) {
        String[] p = line.split("\\|", -1);
        return new UsuarioBiblioteca(p[0], p[1], Tipo.valueOf(p[2]));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", matricula, nome, tipo);
    }
}
