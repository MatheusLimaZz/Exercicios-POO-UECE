package uece.polimorfismo;

public class SecretarioUni extends FuncionarioUni {
    private final int horasSemanais;

    public SecretarioUni(String matricula, String nome, int horasSemanais) {
        super(matricula, nome);
        this.horasSemanais = horasSemanais;
    }

    @Override
    public double calcularSalario() {
        double valorHora = (horasSemanais <= 30) ? 8.0 : 10.0;
        return valorHora * (horasSemanais * 4);
    }
}
