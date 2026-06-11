package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class Maior {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);


        System.out.println("/nEscolha dois numeros: ");
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();


        if (n1 > n2) {
            System.out.println("O primeiro numero é maior: " + n1);
        } else {
            System.out.println("O segundo numero é maior: " + n2);
        }


        sc.close();

    }
}
