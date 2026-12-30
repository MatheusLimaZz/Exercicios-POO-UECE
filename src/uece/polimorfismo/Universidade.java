package uece.polimorfismo;

import java.util.ArrayList;
import java.util.List;

public class Universidade {
    private final String nome;
    private final List<FuncionarioUni> funcionarios = new ArrayList<>();

    public Universidade(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public void adicionarFuncionario(FuncionarioUni f) { funcionarios.add(f); }

    public double calcularTotalFolha() {
        double total = 0;
        for (FuncionarioUni f : funcionarios) total += f.calcularSalario();
        return total;
    }

    public String gerarFolhaPagamento() {
        StringBuilder sb = new StringBuilder("=== Folha de Pagamento - ").append(nome).append(" ===\n");
        for (FuncionarioUni f : funcionarios) {
            sb.append(f.imprimirDados()).append("\n");
        }
        sb.append(String.format("Total pago: R$ %.2f%n", calcularTotalFolha()));
        return sb.toString();
    }
}
