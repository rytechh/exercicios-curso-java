package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class ParImpar {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("/nDigite um numero aqui: ");
        int numero = sc.nextInt();


        if (numero % 2 == 0){
            System.out.println("Esse numero é Par: ");

        } else {
            System.out.println("Esse numero é Impar: ");

        }


        sc.close();


    }
}
