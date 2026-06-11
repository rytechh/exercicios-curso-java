package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class NumerosInteiros {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o primeiro numero inteiro: ");
        int n1 = sc.nextInt();

        System.out.println("Insira o segundo numero inteiro: ");
        int n2 = sc.nextInt();

        System.out.println("Insira o terceiro numero inteiro: ");
        int n3 = sc.nextInt();


        if (n2 < n1 && n2 < n3) {
            System.out.println("O menor é: " + n2);
        } else if (n3 < n1) {
            System.out.println("O menor é: " + n3);
        } else {
            System.out.println("Menor = " + n1);
        }


        sc.close();
    }
}
