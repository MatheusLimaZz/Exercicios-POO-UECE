package uece.trabalho3_biblioteca;

public class Livro {
    private final String id;
    private String titulo;
    private String autor;
    private String editora;
    private String assunto;

    public Livro(String id, String titulo, String autor, String editora, String assunto) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.assunto = assunto;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }
    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }

    public String serialize() {
        return String.join("|", id, titulo, autor, editora, assunto);
    }

    public static Livro deserialize(String line) {
        String[] p = line.split("\\|", -1);
        return new Livro(p[0], p[1], p[2], p[3], p[4]);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s (%s) {%s}", id, titulo, autor, editora, assunto);
    }
}
