package uece.arquivos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/*
 * 2o Trabalho - 2a Etapa (Arq.pdf):
 * Correcao de provas objetivas (10 questoes V/F) por disciplina, com regra:
 *  - Cada linha: RESPOSTAS\tNOME
 *  - Se o aluno marcou todas V ("VVVVVVVVVV") ou todas F ("FFFFFFFFFF"), nota = 0
 *  - Gera dois arquivos: ordem alfabetica e ordem decrescente de nota + media da turma
 */
public class TrabalhoProvasVF {

    public static class ResultadoAluno {
        private final String nome;
        private final int acertos;

        public ResultadoAluno(String nome, int acertos) {
            this.nome = nome;
            this.acertos = acertos;
        }

        public String getNome() { return nome; }
        public int getAcertos() { return acertos; }
    }

    public static Path salvarRespostasDisciplina(Path dir, String disciplina, Map<String, String> alunoParaRespostas)
            throws IOException {
        Files.createDirectories(dir);
        Path arquivo = dir.resolve(disciplina + ".txt");
        List<String> linhas = new ArrayList<>();
        for (Map.Entry<String, String> entry : alunoParaRespostas.entrySet()) {
            linhas.add(entry.getValue().trim().toUpperCase() + "\t" + entry.getKey().trim());
        }
        Files.write(arquivo, linhas, StandardCharsets.UTF_8);
        return arquivo;
    }

    public static int corrigirProva(String respostas, String gabarito) {
        String r = respostas.trim().toUpperCase();
        String g = gabarito.trim().toUpperCase();
        if (r.length() != 10 || g.length() != 10) {
            throw new IllegalArgumentException("Respostas e gabarito devem ter 10 questoes.");
        }
        if (r.equals("VVVVVVVVVV") || r.equals("FFFFFFFFFF")) {
            return 0;
        }
        int pontos = 0;
        for (int i = 0; i < 10; i++) {
            if (r.charAt(i) == g.charAt(i)) {
                pontos++;
            }
        }
        return pontos;
    }

    public static List<ResultadoAluno> gerarResultados(
            Path arquivoDisciplina,
            Path arquivoGabarito,
            Path saidaAlfabetica,
            Path saidaPorNota) throws IOException {

        String gabarito = Files.readAllLines(arquivoGabarito, StandardCharsets.UTF_8).get(0).trim();
        List<ResultadoAluno> resultados = new ArrayList<>();

        for (String linha : Files.readAllLines(arquivoDisciplina, StandardCharsets.UTF_8)) {
            if (linha.trim().isEmpty()) continue;
            String[] partes = linha.split("\t");
            String resp = partes[0].trim();
            String nome = partes[1].trim();
            resultados.add(new ResultadoAluno(nome, corrigirProva(resp, gabarito)));
        }

        List<ResultadoAluno> alfa = new ArrayList<>(resultados);
        alfa.sort(Comparator.comparing(ResultadoAluno::getNome, String.CASE_INSENSITIVE_ORDER));
        List<String> linhasAlfa = new ArrayList<>();
        for (ResultadoAluno ra : alfa) {
            linhasAlfa.add(ra.getNome() + "\t" + ra.getAcertos());
        }
        Files.write(saidaAlfabetica, linhasAlfa, StandardCharsets.UTF_8);

        List<ResultadoAluno> porNota = new ArrayList<>(resultados);
        porNota.sort(Comparator.comparingInt(ResultadoAluno::getAcertos).reversed()
            .thenComparing(ResultadoAluno::getNome, String.CASE_INSENSITIVE_ORDER));

        double soma = 0;
        List<String> linhasNota = new ArrayList<>();
        for (ResultadoAluno ra : porNota) {
            linhasNota.add(ra.getNome() + "\t" + ra.getAcertos());
            soma += ra.getAcertos();
        }
        double media = porNota.isEmpty() ? 0.0 : soma / porNota.size();
        linhasNota.add(String.format("MEDIA_TURMA\t%.2f", media));
        Files.write(saidaPorNota, linhasNota, StandardCharsets.UTF_8);

        return porNota;
    }
}
