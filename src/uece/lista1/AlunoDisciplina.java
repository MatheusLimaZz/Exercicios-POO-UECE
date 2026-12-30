package uece.lista1;

public class AlunoDisciplina {
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;

    public AlunoDisciplina(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() { return nome; }
    public String getMatricula() { return matricula; }
    public double getNota1() { return nota1; }
    public void setNota1(double nota1) { this.nota1 = nota1; }
    public double getNota2() { return nota2; }
    public void setNota2(double nota2) { this.nota2 = nota2; }

    public double calcularMedia() { return (nota1 + nota2) / 2.0; }
}
