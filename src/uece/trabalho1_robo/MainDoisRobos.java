package uece.trabalho1_robo;

import java.util.Random;
import java.util.Scanner;

public class MainDoisRobos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int ax = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int ay = sc.nextInt();

        Robo r1 = new Robo("Vermelho");
        Robo r2 = new Robo("Verde");
        Random rng = new Random(42);

        while (!r1.encontrouAlimento(ax, ay) && !r2.encontrouAlimento(ax, ay)) {
            try { r1.mover(1 + rng.nextInt(4)); } catch (MovimentoInvalidoException ignored) {}
            if (r1.encontrouAlimento(ax, ay)) break;
            try { r2.mover(1 + rng.nextInt(4)); } catch (MovimentoInvalidoException ignored) {}
        }

        System.out.print(ArenaRobo.renderizar(ax, ay, r1, r2));
        Robo vencedor = r1.encontrouAlimento(ax, ay) ? r1 : r2;
        System.out.printf("Vencedor: %s | %s=%d validos/%d invalidos | %s=%d validos/%d invalidos%n",
            vencedor.getCor(),
            r1.getCor(), r1.getMovimentosValidos(), r1.getMovimentosInvalidos(),
            r2.getCor(), r2.getMovimentosValidos(), r2.getMovimentosInvalidos());
    }
}
