package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class Bhaskara {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Insira o valor de a");
        double a = sc.nextDouble();

        System.out.println("Insira o valor de b");
        double b = sc.nextDouble();

        System.out.println("Insira o valor de c");
        double c = sc.nextDouble();


        double delta = b * b - 4 * a * c;

        if (delta < 0 || a == 0) {
            System.out.println("Impossível calcular");
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);


            System.out.println("As raízes da equação são:");

            System.out.printf("x1 = %.5f\n", x1);
            System.out.printf("x2 = %.5f\n", x2);


        }

        sc.close();
    }
}
