package uece.excecoes;

public class ListaInteirosLimitada {
    private static final int MAX = 10;
    private final int[] elementos = new int[MAX];
    private int tamanho = 0;

    public void adicionar(int valor) {
        if (tamanho >= MAX) {
            throw new IllegalStateException("Lista cheia (maximo 10 elementos).");
        }
        elementos[tamanho++] = valor;
    }

    public int obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Indice invalido: " + indice);
        }
        return elementos[indice];
    }

    public int remover(int indice) {
        int removido = obter(indice);
        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        tamanho--;
        return removido;
    }

    public int tamanho() { return tamanho; }
}
