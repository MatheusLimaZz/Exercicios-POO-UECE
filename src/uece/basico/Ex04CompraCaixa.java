package uece.basico;

import java.util.Scanner;

public class Ex04CompraCaixa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) return;
        double caixa = sc.nextDouble();
        int qtd = sc.nextInt();
        double precoUnit = sc.nextDouble();

        double total = qtd * precoUnit;
        if (total > 0.80 * caixa) {
            double totalPrazo = total * 1.10;
            System.out.printf("A prazo (3x de R$ %.2f) | Total: R$ %.2f%n", totalPrazo / 3.0, totalPrazo);
        } else {
            double totalVista = total * 0.95;
            System.out.printf("A vista (5%% desconto) | Total: R$ %.2f%n", totalVista);
        }
    }
}
