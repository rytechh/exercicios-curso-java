package exercicioscurso;

import java.util.Scanner;

public class Inverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.println("Escreva uma palavra, qualquer palavra.");
        String palavra = sc.nextLine();
        String fraseinvertida = new StringBuilder(palavra).reverse().toString();


        System.out.println("A palavra invertida fica: " + fraseinvertida);




        sc.close();
    }
}
