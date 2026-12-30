package uece.polimorfismo;

public class Assalariado extends Colaborador {
    private final double salarioNominal;

    public Assalariado(String nome, int horasTrabalhadas, double salarioNominal) {
        super(nome, horasTrabalhadas);
        this.salarioNominal = salarioNominal;
    }

    @Override
    public double calcularSalario() {
        return salarioNominal;
    }
}
