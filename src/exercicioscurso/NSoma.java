package exercicioscurso;

import java.util.Scanner;

public class NSoma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Digite um numero N: ");
        int n = sc.nextInt();

        int soma = 0;
        for (int i = 1; i <= n; i++){
            soma += i;
        }

        System.out.printf("A soma de 1 até " + n + " é: " + soma);


            sc.close();
    }
}
