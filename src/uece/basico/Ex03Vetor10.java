package uece.basico;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Ex03Vetor10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];
        for (int i = 0; i < 10; i++) {
            if (!sc.hasNextInt()) return;
            v[i] = sc.nextInt();
        }

        Set<Integer> vistos = new LinkedHashSet<>();
        Set<Integer> repetidos = new LinkedHashSet<>();
        int negativos = 0;
        int soma = 0;
        for (int x : v) {
            if (!vistos.add(x)) repetidos.add(x);
            if (x < 0) negativos++;
            soma += x;
        }

        System.out.println("Repetidos: " + (repetidos.isEmpty() ? "Nenhum" : repetidos));
        System.out.println("Menores que 0: " + negativos);
        System.out.println("Soma: " + soma);

        System.out.print("Ordem inversa:");
        for (int i = v.length - 1; i >= 0; i--) System.out.print(" " + v[i]);
        System.out.println();

        int[] ordenado = Arrays.copyOf(v, v.length);
        Arrays.sort(ordenado);
        System.out.println("Ordenado: " + Arrays.toString(ordenado));
    }
}
