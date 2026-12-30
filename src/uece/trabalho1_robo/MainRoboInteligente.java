package uece.trabalho1_robo;

import java.util.Random;
import java.util.Scanner;

public class MainRoboInteligente {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int ax = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int ay = sc.nextInt();

        Random rng = new Random(42);
        Robo normal = new Robo("Normal");
        RoboInteligente inteligente = new RoboInteligente("Inteligente", rng);

        while (!normal.encontrouAlimento(ax, ay) && !inteligente.encontrouAlimento(ax, ay)) {
            try { normal.mover(1 + rng.nextInt(4)); } catch (MovimentoInvalidoException ignored) {}
            if (normal.encontrouAlimento(ax, ay)) break;
            try { inteligente.mover(1 + rng.nextInt(4)); } catch (MovimentoInvalidoException ignored) {}
        }

        System.out.print(ArenaRobo.renderizar(ax, ay, normal, inteligente));
        Robo vencedor = normal.encontrouAlimento(ax, ay) ? normal : inteligente;
        System.out.printf("Vencedor: %s | Normal=%d/%d | Inteligente=%d/%d%n",
            vencedor.getCor(),
            normal.getMovimentosValidos(), normal.getMovimentosInvalidos(),
            inteligente.getMovimentosValidos(), inteligente.getMovimentosInvalidos());
    }
}
