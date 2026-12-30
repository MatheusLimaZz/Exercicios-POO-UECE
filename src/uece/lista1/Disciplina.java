package uece.lista1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Disciplina {
    private final String codigo;
    private final String nome;
    private final int maxAlunos;
    private final List<AlunoDisciplina> alunos = new ArrayList<>();

    public Disciplina(String codigo, String nome, int maxAlunos) {
        this.codigo = codigo;
        this.nome = nome;
        this.maxAlunos = maxAlunos;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }

    public boolean matricular(AlunoDisciplina aluno) {
        if (alunos.size() >= maxAlunos) return false;
        alunos.add(aluno);
        return true;
    }

    public boolean atribuirOuAlterarNotas(String matricula, double n1, double n2) {
        for (AlunoDisciplina a : alunos) {
            if (a.getMatricula().equals(matricula)) {
                a.setNota1(n1);
                a.setNota2(n2);
                return true;
            }
        }
        return false;
    }

    public String gerarEstatisticas() {
        if (alunos.isEmpty()) return "Sem alunos matriculados.";
        AlunoDisciplina melhor = alunos.get(0);
        int aprovados = 0;
        double soma = 0;
        for (AlunoDisciplina a : alunos) {
            double m = a.calcularMedia();
            soma += m;
            if (m >= 7.0) aprovados++;
            if (m > melhor.calcularMedia()) melhor = a;
        }
        int reprovados = alunos.size() - aprovados;
        return String.format("Melhor: %s (%.2f) | Aprovados: %d | Reprovados: %d | Media turma: %.2f",
            melhor.getNome(), melhor.calcularMedia(), aprovados, reprovados, soma / alunos.size());
    }

    public List<AlunoDisciplina> listarOrdemAlfabetica() {
        List<AlunoDisciplina> copia = new ArrayList<>(alunos);
        copia.sort(Comparator.comparing(AlunoDisciplina::getNome, String.CASE_INSENSITIVE_ORDER));
        return copia;
    }

    public List<AlunoDisciplina> listarPorMediaDecrescente() {
        List<AlunoDisciplina> copia = new ArrayList<>(alunos);
        copia.sort(Comparator.comparingDouble(AlunoDisciplina::calcularMedia).reversed());
        return copia;
    }
}
