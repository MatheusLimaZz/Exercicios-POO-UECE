package uece.polimorfismo;

public class FuncionarioUni {
    public static final double SALARIO_MINIMO = 1000.0;
    private final String matricula;
    private final String nome;

    public FuncionarioUni(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }

    public double calcularSalario() { return SALARIO_MINIMO; }

    public String imprimirDados() {
        return String.format("[%s] %s | Salario: R$ %.2f", matricula, nome, calcularSalario());
    }
}
