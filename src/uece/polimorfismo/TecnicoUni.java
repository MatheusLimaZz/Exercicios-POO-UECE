package uece.polimorfismo;

public class TecnicoUni extends FuncionarioUni {
    private final int horasExtras;

    public TecnicoUni(String matricula, String nome, int horasExtras) {
        super(matricula, nome);
        this.horasExtras = Math.max(0, horasExtras);
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + horasExtras * 15.0;
    }
}
