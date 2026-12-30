package uece.trabalho1_robo;

public class Robo {
    public static final int LIMITE = 5; /* area 5x5: coordenadas 0..4 */
    protected int x;
    protected int y;
    private final String cor;
    private int movimentosValidos;
    private int movimentosInvalidos;

    public Robo(String cor) {
        this.cor = cor;
        this.x = 0;
        this.y = 0;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    public String getCor() { return cor; }
    public int getMovimentosValidos() { return movimentosValidos; }
    public int getMovimentosInvalidos() { return movimentosInvalidos; }

    public void mover(String direcao) throws MovimentoInvalidoException {
        int nx = x;
        int ny = y;
        String dir = direcao == null ? "" : direcao.trim().toLowerCase();
        switch (dir) {
            case "up": ny++; break;
            case "down": ny--; break;
            case "right": nx++; break;
            case "left": nx--; break;
            default:
                movimentosInvalidos++;
                throw new MovimentoInvalidoException(direcao);
        }
        if (nx < 0 || ny < 0 || nx >= LIMITE || ny >= LIMITE) {
            movimentosInvalidos++;
            throw new MovimentoInvalidoException(dir + " a partir de (" + x + "," + y + ")");
        }
        x = nx;
        y = ny;
        movimentosValidos++;
    }

    public void mover(int codigo) throws MovimentoInvalidoException {
        switch (codigo) {
            case 1: mover("up"); break;
            case 2: mover("down"); break;
            case 3: mover("right"); break;
            case 4: mover("left"); break;
            default:
                movimentosInvalidos++;
                throw new MovimentoInvalidoException("codigo " + codigo);
        }
    }

    public boolean encontrouAlimento(int ax, int ay) {
        return x == ax && y == ay;
    }
}
