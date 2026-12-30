package uece.trabalho3_biblioteca;

import java.time.LocalDate;

public class Emprestimo {
    private final String id;
    private final String livroId;
    private final String usuarioMatricula;
    private final LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private double multaPaga;

    public Emprestimo(String id, String livroId, String usuarioMatricula,
                      LocalDate dataEmprestimo, LocalDate dataDevolucao, double multaPaga) {
        this.id = id;
        this.livroId = livroId;
        this.usuarioMatricula = usuarioMatricula;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.multaPaga = multaPaga;
    }

    public String getId() { return id; }
    public String getLivroId() { return livroId; }
    public String getUsuarioMatricula() { return usuarioMatricula; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public double getMultaPaga() { return multaPaga; }
    public boolean isDevolvido() { return dataDevolucao != null; }

    public void registrarDevolucao(LocalDate dataDev, double multa) {
        this.dataDevolucao = dataDev;
        this.multaPaga = multa;
    }

    public String serialize() {
        String dev = (dataDevolucao == null) ? "" : dataDevolucao.toString();
        return String.join("|", id, livroId, usuarioMatricula, dataEmprestimo.toString(),
            dev, String.format(java.util.Locale.US, "%.2f", multaPaga));
    }

    public static Emprestimo deserialize(String line) {
        String[] p = line.split("\\|", -1);
        LocalDate dev = p[4].isEmpty() ? null : LocalDate.parse(p[4]);
        return new Emprestimo(p[0], p[1], p[2], LocalDate.parse(p[3]), dev, Double.parseDouble(p[5]));
    }
}
