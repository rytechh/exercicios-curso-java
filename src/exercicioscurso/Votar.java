package exercicioscurso;

import java.util.Scanner;

public class Votar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade = sc.nextInt();

        String resultadoIdade = (idade >= 16) ? "Permitido votar" : "Idade minima necessaria";
        System.out.println(resultadoIdade);
    }
}
