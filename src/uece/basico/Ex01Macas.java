package uece.basico;

import java.util.Scanner;

public class Ex01Macas {
    public static double calcularCusto(int qtd) {
        double preco = (qtd < 12) ? 1.30 : 1.00;
        return qtd * preco;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int qtd = sc.nextInt();
        System.out.printf("Custo total: R$ %.2f%n", calcularCusto(qtd));
    }
}
