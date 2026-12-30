package uece.basico;

import java.util.Scanner;

public class Ex02Triangulo {
    public static String classificar(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 || a >= b + c || b >= a + c || c >= a + b) {
            return "Nao forma triangulo";
        }
        if (a == b && b == c) return "Equilatero";
        if (a == b || b == c || a == c) return "Isosceles";
        return "Escaleno";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextDouble()) return;
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        System.out.println(classificar(a, b, c));
    }
}
