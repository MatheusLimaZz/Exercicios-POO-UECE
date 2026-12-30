package uece.polimorfismo;

public class Horista extends Colaborador {
    private final double valorHora;

    public Horista(String nome, int horasTrabalhadas, double valorHora) {
        super(nome, horasTrabalhadas);
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return getHorasTrabalhadas() * valorHora;
    }
}
