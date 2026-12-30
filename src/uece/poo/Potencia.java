package uece.poo;

public class Potencia {
    private final int x;
    private final int y;

    public Potencia(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double elevar() {
        if (y == 0) return 1.0;
        int exp = Math.abs(y);
        double res = 1.0;
        for (int i = 0; i < exp; i++) res *= x;
        return y < 0 ? (1.0 / res) : res;
    }
}
