package exercicioscurso;

import java.util.Scanner;

public class Soma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro numero!");
        int a = sc.nextInt();
        System.out.println("Digite o segundo numero!");
        int b = sc.nextInt();


        int soma = a + b;
        System.out.println("O resultado é = " + soma);


        sc.close();
    }
}
