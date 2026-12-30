package uece.trabalho1_robo;

import java.util.Scanner;

public class MainRoboManual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Robo robo = new Robo("Azul");
        System.out.print("Posicao do alimento (x y em 0..4): ");
        if (!sc.hasNextInt()) return;
        int ax = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int ay = sc.nextInt();

        while (!robo.encontrouAlimento(ax, ay)) {
            System.out.print(ArenaRobo.renderizar(ax, ay, robo));
            System.out.print("Movimento (up/down/left/right ou 1-4): ");
            if (!sc.hasNext()) break;
            String tok = sc.next();
            try {
                if (tok.matches("[1-4]")) {
                    robo.mover(Integer.parseInt(tok));
                } else {
                    robo.mover(tok);
                }
                System.out.printf("Posicao atual: (%d,%d)%n", robo.getX(), robo.getY());
            } catch (MovimentoInvalidoException e) {
                System.out.println(e.getMessage());
            }
        }
        if (robo.encontrouAlimento(ax, ay)) {
            System.out.printf("Robo %s encontrou o alimento em %d movimentos!%n",
                robo.getCor(), robo.getMovimentosValidos());
        }
    }
}
