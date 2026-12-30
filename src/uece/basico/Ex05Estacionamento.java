package uece.basico;

import java.util.Scanner;

public class Ex05Estacionamento {
    public static double calcularPagamento(int he, int me, int hs, int ms) {
        int inicio = he * 60 + me;
        int fim = hs * 60 + ms;
        if (fim < inicio) fim += 24 * 60;
        int diffMin = Math.max(1, fim - inicio);
        int horas = (diffMin + 59) / 60; /* hora cheia */
        if (horas == 1) return 5.0;
        if (horas == 2) return 8.0;
        return 8.0 + (horas - 2) * 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int he = sc.nextInt(), me = sc.nextInt(), hs = sc.nextInt(), ms = sc.nextInt();
        System.out.printf("Valor a pagar: R$ %.2f%n", calcularPagamento(he, me, hs, ms));
    }
}
