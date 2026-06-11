package exercicioscurso;

import java.util.Locale;
import java.util.Scanner;

public class MediaAritmetica {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Digite sua primeira nota!");
        double nota1 = sc.nextDouble();

        System.out.println("Digite a sua segunda nota!");
        double nota2 = sc.nextDouble();

        System.out.println("Digite a sua terceira nota!");
        double nota3 = sc.nextDouble();


        double calc = (nota1 + nota2 + nota3) / 3;
        System.out.printf("A sua media aritmetica é = %.2f", calc);


        sc.close();
    }
}
