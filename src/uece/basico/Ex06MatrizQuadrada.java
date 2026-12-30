package uece.basico;

import java.util.Scanner;

public class Ex06MatrizQuadrada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        int[][] m = new int[n][n];

        int somaTotal = 0;
        int somaDiag = 0;
        boolean ehDiagonal = true;
        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (!sc.hasNextInt()) return;
                m[i][j] = sc.nextInt();
                somaTotal += m[i][j];
                if (i == j) {
                    somaDiag += m[i][j];
                } else if (m[i][j] != 0) {
                    ehDiagonal = false;
                }
                if (m[i][j] > maior) maior = m[i][j];
                if (m[i][j] < menor) menor = m[i][j];
            }
        }

        System.out.println("Soma total: " + somaTotal);
        System.out.println("Soma diagonal principal: " + somaDiag);
        System.out.println("Matriz diagonal: " + ehDiagonal);
        System.out.printf("Maior: %d | Menor: %d%n", maior, menor);
    }
}
