package exercicioscurso;

import java.util.Scanner;

public class ParOrImpar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero!");

        double num = sc.nextDouble();

        if (num % 2 == 0) {

            System.out.println("Seu numero é PAR!");
        } else {
            System.out.println("Seu numero é IMPAR!");
        }

        sc.close();
    }
}
