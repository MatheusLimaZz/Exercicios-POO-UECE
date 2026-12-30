package uece.trabalho1_robo;

public class ArenaRobo {
    public static String renderizar(int ax, int ay, Robo... robos) {
        char[][] grade = new char[Robo.LIMITE][Robo.LIMITE];
        for (int r = 0; r < Robo.LIMITE; r++) {
            for (int c = 0; c < Robo.LIMITE; c++) {
                grade[r][c] = '.';
            }
        }
        if (ax >= 0 && ax < Robo.LIMITE && ay >= 0 && ay < Robo.LIMITE) {
            grade[ay][ax] = 'A';
        }
        for (int i = 0; i < robos.length; i++) {
            Robo rb = robos[i];
            grade[rb.getY()][rb.getX()] = (char) ('1' + i);
        }

        StringBuilder sb = new StringBuilder();
        for (int y = Robo.LIMITE - 1; y >= 0; y--) {
            for (int x = 0; x < Robo.LIMITE; x++) {
                sb.append(grade[y][x]).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
