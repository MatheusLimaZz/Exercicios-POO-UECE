package uece.polimorfismo;

public class MatrizDeInteiros {
    private final int[][] dados;

    public MatrizDeInteiros(int ordem) {
        if (ordem <= 0) throw new IllegalArgumentException("Ordem deve ser > 0");
        this.dados = new int[ordem][ordem];
    }

    public boolean setValor(int linha, int coluna, int valor) {
        if (linha < 0 || linha >= dados.length || coluna < 0 || coluna >= dados[0].length) {
            System.out.println("Erro: indice fora da ordem da matriz.");
            return false;
        }
        dados[linha][coluna] = valor;
        return true;
    }

    public boolean ehQuadrada() {
        return dados.length == dados[0].length;
    }

    public int total() {
        int soma = 0;
        for (int[] row : dados) {
            for (int v : row) soma += v;
        }
        return soma;
    }

    public int buscarLinha(int valor) {
        for (int i = 0; i < dados.length; i++) {
            for (int j = 0; j < dados[i].length; j++) {
                if (dados[i][j] == valor) return i;
            }
        }
        return -1;
    }
}
