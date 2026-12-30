package uece.arquivos;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/*
 * Exercicios dos slides de Manipulacao de Arquivos (Arqt.pdf):
 *  - p.10: inspecionar diretorio (arquivo + tamanho, diretorio + quantidade de itens)
 *  - p.15: processar notas.txt (media e situacao: Aprovado / Prova Final / Reprovado)
 *  - p.20: escrever texto em arquivo com FileOutputStream
 *  - p.22: copiar arq1 -> arq2, append arq1 -> arq2 e imprimir arq1
 */
public class UtilitariosArquivos {

    public static List<String> inspecionarDiretorio(File dir) {
        List<String> linhas = new ArrayList<>();
        File[] filhos = dir.listFiles();
        if (filhos == null) return linhas;
        for (File f : filhos) {
            if (f.isDirectory()) {
                File[] sub = f.listFiles();
                int qtd = (sub == null) ? 0 : sub.length;
                linhas.add(String.format("[DIR]  %s (%d itens)", f.getName(), qtd));
            } else {
                linhas.add(String.format("[ARQ]  %s (%d bytes)", f.getName(), f.length()));
            }
        }
        return linhas;
    }

    public static List<String> processarNotas(Path notasFile) throws IOException {
        List<String> resultado = new ArrayList<>();
        for (String linha : Files.readAllLines(notasFile, StandardCharsets.UTF_8)) {
            String trimmed = linha.trim();
            if (trimmed.isEmpty()) continue;
            String[] partes = trimmed.split("[;\t]");
            String nome = partes[0].trim();
            double n1 = Double.parseDouble(partes[1].trim().replace(',', '.'));
            double n2 = Double.parseDouble(partes[2].trim().replace(',', '.'));
            double media = (n1 + n2) / 2.0;
            String sit = (media >= 7.0) ? "Aprovado" : (media >= 4.0 ? "Prova Final" : "Reprovado");
            resultado.add(String.format("%s | Media: %.2f | %s", nome, media, sit));
        }
        return resultado;
    }

    public static void escreverComStream(Path destino, String texto) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(destino.toFile())) {
            fos.write(texto.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static void copiar(Path arq1, Path arq2) throws IOException {
        String conteudo = Files.readString(arq1, StandardCharsets.UTF_8);
        Files.writeString(arq2, conteudo, StandardCharsets.UTF_8,
            StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static void copiarAppend(Path arq1, Path arq2) throws IOException {
        String conteudo = Files.readString(arq1, StandardCharsets.UTF_8);
        Files.writeString(arq2, conteudo, StandardCharsets.UTF_8,
            StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static String lerTodoTexto(Path arq1) throws IOException {
        return Files.readString(arq1, StandardCharsets.UTF_8);
    }
}
