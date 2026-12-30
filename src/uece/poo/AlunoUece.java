package uece.poo;

import java.util.ArrayList;
import java.util.List;

public class AlunoUece {
    private String nome;
    private String curso;
    private int anoNascimento;
    private int matricula;
    private final List<String> disciplinas = new ArrayList<>();

    public AlunoUece(String nome, String curso, int anoNascimento, int matricula) {
        this.nome = nome;
        this.curso = curso;
        this.anoNascimento = anoNascimento;
        this.matricula = matricula;
    }

    public void matricularDisciplina(String disciplina) { disciplinas.add(disciplina); }

    public String gerarHistorico() {
        return String.format("Aluno: %s | Matricula: %d | Curso: %s | Nasc: %d | Disciplinas: %s",
            nome, matricula, curso, anoNascimento, disciplinas);
    }
}
