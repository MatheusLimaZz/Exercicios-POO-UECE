package uece.polimorfismo;

public class Comissionado extends Colaborador {
    private final double percentualComissao; /* ex.: 0.10 para 10% */
    private final double totalVendas;

    public Comissionado(String nome, int horasTrabalhadas, double percentualComissao, double totalVendas) {
        super(nome, horasTrabalhadas);
        this.percentualComissao = percentualComissao;
        this.totalVendas = totalVendas;
    }

    @Override
    public double calcularSalario() {
        return totalVendas * percentualComissao;
    }
}
