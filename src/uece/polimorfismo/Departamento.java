package uece.polimorfismo;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private final String codigo;
    private final String nome;
    private final List<Colaborador> colaboradores = new ArrayList<>();

    public Departamento(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }

    public void adicionarColaborador(Colaborador c) { colaboradores.add(c); }
    public boolean removerColaborador(String nomeColab) {
        return colaboradores.removeIf(c -> c.getNome().equalsIgnoreCase(nomeColab));
    }

    public double calcularTotalFolha() {
        double total = 0;
        for (Colaborador c : colaboradores) total += c.calcularSalario();
        return total;
    }

    public String gerarFolhaSalarial() {
        StringBuilder sb = new StringBuilder("Departamento: ").append(nome).append(" (").append(codigo).append(")\n");
        for (Colaborador c : colaboradores) {
            sb.append(String.format(" - %s: R$ %.2f%n", c.getNome(), c.calcularSalario()));
        }
        sb.append(String.format("Total folha: R$ %.2f%n", calcularTotalFolha()));
        return sb.toString();
    }
}
