package exercicioscurso;

import java.util.Scanner;

public class Vogal {
    private static String a;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escreva uma palavra e eu direi quantas vogais ela possui.");
        String palavra = sc.nextLine().toLowerCase();

        int contador = 0;

        for (int i = 0; i < palavra.length(); i++) {

            char letra = palavra.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){
                contador++;
            }
        }

        System.out.println("Quantidade de vogais: " + contador);

        sc.close();


    }
}
