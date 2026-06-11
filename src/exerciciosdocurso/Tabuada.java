package exerciciosdocurso;

import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero de 1 a 10 para ver a tabuada: ");
        int escolha = sc.nextInt();
        System.out.println("/nTabuada do " + escolha + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(escolha + " x " + i + " = " + (escolha * i));


        }


        sc.close();


    }
}
