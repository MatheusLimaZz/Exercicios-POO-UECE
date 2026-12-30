package uece.polimorfismo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TestePolimorfismo {
    public static void main(String[] args) {
        Departamento d1 = new Departamento("D1", "Vendas");
        d1.adicionarColaborador(new Comissionado("Ana", 160, 0.10, 30000));
        Departamento d2 = new Departamento("D2", "TI");
        d2.adicionarColaborador(new Assalariado("Carlos", 160, 5000));
        d2.adicionarColaborador(new Horista("Beto", 100, 40));

        List<Departamento> deps = new ArrayList<>(List.of(d1, d2));
        deps.sort(Comparator.comparingDouble(Departamento::calcularTotalFolha).reversed());
        for (Departamento d : deps) System.out.print(d.gerarFolhaSalarial());

        Universidade uece = new Universidade("UECE");
        uece.adicionarFuncionario(new ProfessorUni("P1", "Dr. Paulo", ProfessorUni.Titulacao.DOUTOR, 40, true));
        uece.adicionarFuncionario(new SecretarioUni("S1", "Joana", 40));
        uece.adicionarFuncionario(new TecnicoUni("T1", "Marcos", 10));
        System.out.print(uece.gerarFolhaPagamento());
    }
}
