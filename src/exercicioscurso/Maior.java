package exercicioscurso;

import java.util.Scanner;

public class Maior {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o primeiro numero!");
        int number1 = sc.nextInt();

        System.out.println("Informe o segundo numero!");
        int number2 = sc.nextInt();


        if (number2 > number1) {
            System.out.println("O maior numero é o segundo" + ": " + number2);
        } else {
            System.out.println("O maior numero é o primeiro" + ": " + number1);
        }


        sc.close();
    }
}
