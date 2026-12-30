package uece.basico;

import java.util.Scanner;

public class ConhecendoEx02MaisNovoMaisVelho {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nomeNovo = "", nomeVelho = "";
        int idadeNovo = Integer.MAX_VALUE, idadeVelho = Integer.MIN_VALUE;

        for (int i = 0; i < 5; i++) {
            if (!sc.hasNext()) return;
            String nome = sc.next();
            if (!sc.hasNextInt()) return;
            int idade = sc.nextInt();
            if (idade < idadeNovo) { idadeNovo = idade; nomeNovo = nome; }
            if (idade > idadeVelho) { idadeVelho = idade; nomeVelho = nome; }
        }
        System.out.printf("Mais nova: %s (%d) | Mais velha: %s (%d)%n",
            nomeNovo, idadeNovo, nomeVelho, idadeVelho);
    }
}
