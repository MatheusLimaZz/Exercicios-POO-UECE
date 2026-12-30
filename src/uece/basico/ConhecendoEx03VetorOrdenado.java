package uece.basico;

import java.util.Arrays;
import java.util.Scanner;

public class ConhecendoEx03VetorOrdenado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[7];
        for (int i = 0; i < 7; i++) {
            if (!sc.hasNextInt()) return;
            v[i] = sc.nextInt();
        }
        if (!sc.hasNextInt()) return;
        int x = sc.nextInt();

        int pos = -1;
        for (int i = 0; i < 7; i++) {
            if (v[i] == x) { pos = i; break; }
        }
        System.out.println(pos >= 0 ? ("Encontrado na posicao " + pos) : "Nao encontrado");

        boolean ordenado = true;
        for (int i = 1; i < 7; i++) {
            if (v[i] < v[i - 1]) { ordenado = false; break; }
        }
        if (ordenado) {
            System.out.println("Vetor ja esta em ordem crescente.");
        } else {
            Arrays.sort(v);
            System.out.println("Vetor ordenado: " + Arrays.toString(v));
        }
    }
}
