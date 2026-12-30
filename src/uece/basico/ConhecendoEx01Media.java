package uece.basico;

import java.util.Scanner;

public class ConhecendoEx01Media {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) return;
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double media = (a + b) / 2.0;
        System.out.printf("Media: %.2f -> %s%n", media, (media > 7.0 ? "Aprovado" : "Reprovado"));
    }
}
