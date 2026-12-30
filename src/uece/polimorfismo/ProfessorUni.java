package uece.polimorfismo;

public class ProfessorUni extends FuncionarioUni {
    public enum Titulacao { MESTRE, DOUTOR }

    private final Titulacao titulacao;
    private final int cargaHoraria;
    private final boolean coordenador;

    public ProfessorUni(String matricula, String nome, Titulacao titulacao, int cargaHoraria, boolean coordenador) {
        super(matricula, nome);
        this.titulacao = titulacao;
        this.cargaHoraria = cargaHoraria;
        this.coordenador = coordenador;
    }

    @Override
    public double calcularSalario() {
        double valorHora = (titulacao == Titulacao.DOUTOR) ? 100.0 : 80.0;
        double base = valorHora * cargaHoraria;
        return coordenador ? base * 1.20 : base;
    }
}
