package uece.polimorfismo;

public abstract class Colaborador {
    private final String nome;
    private int horasTrabalhadas;

    public Colaborador(String nome, int horasTrabalhadas) {
        this.nome = nome;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public String getNome() { return nome; }
    public int getHorasTrabalhadas() { return horasTrabalhadas; }
    public abstract double calcularSalario();
}
