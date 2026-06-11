package exercicioscurso;

import java.util.Locale;
import java.util.Scanner;

public class ConversaoTemp {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Me informe a temparatura e farei a conversao para voce!");
        double c = sc.nextDouble();


        double conv = (c * 1.8) + 32;
        System.out.println("A temperatura em Fahrenheit é = " + conv);


        sc.close();
    }
}
