package uece.trabalho3_biblioteca;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 * 3o Trabalho (T3.pdf - Sistema 01: Sistema de Biblioteca).
 * Camada de servico desacoplada da GUI Swing, com persistencia em arquivos .txt.
 */
public class BibliotecaService {
    private static final long PRAZO_DIAS = 7L;

    private final Path dataDir;
    private final Map<String, Livro> livros = new LinkedHashMap<>();
    private final Map<String, UsuarioBiblioteca> usuarios = new LinkedHashMap<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();

    public BibliotecaService(Path dataDir) throws IOException {
        this.dataDir = dataDir;
        Files.createDirectories(dataDir);
        carregar();
    }

    /* --- CRUD Livros --- */
    public void salvarLivro(Livro livro) throws IOException {
        livros.put(livro.getId(), livro);
        persistir();
    }

    public boolean removerLivro(String id) throws IOException {
        if (livros.remove(id) == null) return false;
        persistir();
        return true;
    }

    public Livro buscarLivro(String id) { return livros.get(id); }

    public List<Livro> pesquisarLivros(String termo) {
        String t = termo.toLowerCase();
        List<Livro> res = new ArrayList<>();
        for (Livro l : livros.values()) {
            if (l.getTitulo().toLowerCase().contains(t)
                || l.getAutor().toLowerCase().contains(t)
                || l.getAssunto().toLowerCase().contains(t)) {
                res.add(l);
            }
        }
        return res;
    }

    public List<Livro> listarLivros() { return new ArrayList<>(livros.values()); }

    /* --- CRUD Usuarios --- */
    public void salvarUsuario(UsuarioBiblioteca u) throws IOException {
        usuarios.put(u.getMatricula(), u);
        persistir();
    }

    public boolean removerUsuario(String matricula) throws IOException {
        if (usuarios.remove(matricula) == null) return false;
        persistir();
        return true;
    }

    public UsuarioBiblioteca buscarUsuario(String matricula) { return usuarios.get(matricula); }
    public List<UsuarioBiblioteca> listarUsuarios() { return new ArrayList<>(usuarios.values()); }

    /* --- Regras de Emprestimo, Devolucao e Sugestao --- */
    public Emprestimo emprestar(String livroId, String matricula, LocalDate dataEmprestimo) throws IOException {
        Livro livro = livros.get(livroId);
        UsuarioBiblioteca u = usuarios.get(matricula);
        if (livro == null || u == null) {
            throw new IllegalArgumentException("Livro ou usuario nao encontrado.");
        }

        int ativos = 0;
        for (Emprestimo e : emprestimos) {
            if (!e.isDevolvido() && e.getLivroId().equals(livroId)) {
                throw new IllegalStateException("Livro ja esta emprestado.");
            }
            if (!e.isDevolvido() && e.getUsuarioMatricula().equals(matricula)) {
                ativos++;
                long dias = ChronoUnit.DAYS.between(e.getDataEmprestimo(), dataEmprestimo);
                if (dias > PRAZO_DIAS) {
                    throw new IllegalStateException("Usuario possui entrega em atraso.");
                }
            }
        }
        if (ativos >= u.getLimiteEmprestimos()) {
            throw new IllegalStateException("Usuario atingiu o limite simultaneo de emprestimos ("
                + u.getLimiteEmprestimos() + ").");
        }

        String empId = "E" + (emprestimos.size() + 1);
        Emprestimo emp = new Emprestimo(empId, livroId, matricula, dataEmprestimo, null, 0.0);
        emprestimos.add(emp);
        persistir();
        return emp;
    }

    public double devolver(String emprestimoId, LocalDate dataDevolucao) throws IOException {
        Emprestimo alvo = null;
        for (Emprestimo e : emprestimos) {
            if (e.getId().equals(emprestimoId)) { alvo = e; break; }
        }
        if (alvo == null || alvo.isDevolvido()) {
            throw new IllegalArgumentException("Emprestimo invalido ou ja devolvido.");
        }
        UsuarioBiblioteca u = usuarios.get(alvo.getUsuarioMatricula());
        long dias = ChronoUnit.DAYS.between(alvo.getDataEmprestimo(), dataDevolucao);
        long atraso = Math.max(0L, dias - PRAZO_DIAS);
        double multa = atraso * u.getMultaDiaria();
        alvo.registrarDevolucao(dataDevolucao, multa);
        persistir();
        return multa;
    }

    public List<Livro> sugerirLivros(String livroId) {
        Livro base = livros.get(livroId);
        List<Livro> sugestoes = new ArrayList<>();
        if (base == null) return sugestoes;
        for (Livro l : livros.values()) {
            if (!l.getId().equals(livroId) && l.getAssunto().equalsIgnoreCase(base.getAssunto())) {
                sugestoes.add(l);
            }
        }
        return sugestoes;
    }

    public String relatorioUsuario(String matricula) {
        UsuarioBiblioteca u = usuarios.get(matricula);
        if (u == null) return "Usuario nao encontrado.";
        StringBuilder sb = new StringBuilder("Relatorio Usuario: ").append(u).append("\n");
        double totalGasto = 0.0;
        for (Emprestimo e : emprestimos) {
            if (e.getUsuarioMatricula().equals(matricula)) {
                Livro l = livros.get(e.getLivroId());
                String titulo = (l != null) ? l.getTitulo() : e.getLivroId();
                sb.append(String.format(" - [%s] %s | Emp: %s | Dev: %s | Multa: R$ %.2f%n",
                    e.getId(), titulo, e.getDataEmprestimo(),
                    e.isDevolvido() ? e.getDataDevolucao() : "Em aberto", e.getMultaPaga()));
                totalGasto += e.getMultaPaga();
            }
        }
        sb.append(String.format("Total gasto em multas: R$ %.2f%n", totalGasto));
        return sb.toString();
    }

    public String relatorioLivro(String livroId) {
        Livro l = livros.get(livroId);
        if (l == null) return "Livro nao encontrado.";
        StringBuilder sb = new StringBuilder("Relatorio Livro: ").append(l).append("\n");
        for (Emprestimo e : emprestimos) {
            if (e.getLivroId().equals(livroId)) {
                sb.append(String.format(" - [%s] Usuario %s | Emp: %s | Dev: %s%n",
                    e.getId(), e.getUsuarioMatricula(), e.getDataEmprestimo(),
                    e.isDevolvido() ? e.getDataDevolucao() : "Em aberto"));
            }
        }
        return sb.toString();
    }

    public List<Emprestimo> listarEmprestimos() { return new ArrayList<>(emprestimos); }

    /* --- Persistencia em .txt --- */
    private void persistir() throws IOException {
        List<String> lLines = new ArrayList<>();
        for (Livro l : livros.values()) lLines.add(l.serialize());
        Files.write(dataDir.resolve("livros.txt"), lLines, StandardCharsets.UTF_8);

        List<String> uLines = new ArrayList<>();
        for (UsuarioBiblioteca u : usuarios.values()) uLines.add(u.serialize());
        Files.write(dataDir.resolve("usuarios.txt"), uLines, StandardCharsets.UTF_8);

        List<String> eLines = new ArrayList<>();
        for (Emprestimo e : emprestimos) eLines.add(e.serialize());
        Files.write(dataDir.resolve("emprestimos.txt"), eLines, StandardCharsets.UTF_8);
    }

    private void carregar() throws IOException {
        Path lp = dataDir.resolve("livros.txt");
        if (Files.exists(lp)) {
            for (String line : Files.readAllLines(lp, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    Livro l = Livro.deserialize(line);
                    livros.put(l.getId(), l);
                }
            }
        }
        Path up = dataDir.resolve("usuarios.txt");
        if (Files.exists(up)) {
            for (String line : Files.readAllLines(up, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    UsuarioBiblioteca u = UsuarioBiblioteca.deserialize(line);
                    usuarios.put(u.getMatricula(), u);
                }
            }
        }
        Path ep = dataDir.resolve("emprestimos.txt");
        if (Files.exists(ep)) {
            for (String line : Files.readAllLines(ep, StandardCharsets.UTF_8)) {
                if (!line.trim().isEmpty()) {
                    emprestimos.add(Emprestimo.deserialize(line));
                }
            }
        }
    }
}
