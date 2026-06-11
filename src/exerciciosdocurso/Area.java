package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double areaTrianguloRetangulo = (a * c) / 2;
        System.out.printf("A área do triângulo retângulo é = %.3f\n", areaTrianguloRetangulo);


        double a1 = sc.nextDouble();
        double b1 = sc.nextDouble();
        double c1 = sc.nextDouble();

        double pi = 3.14159;

        double areaDoCirculo = pi * (c1 * c1);
        System.out.printf("A aréa do círculo é = %.3f\n", areaDoCirculo);


        double a2 = sc.nextDouble();
        double b2 = sc.nextDouble();
        double c2 = sc.nextDouble();

        double areaDoTrapezio = (a + b) * c / (2);
        System.out.printf("A área do trapézio é = %.3f\n", areaDoTrapezio);


        double a3 = sc.nextDouble();
        double b3 = sc.nextDouble();
        double c3 = sc.nextDouble();

        double areaDoQuadrado = b * b;
        System.out.printf("A área do quadrado é = %.3f\n", areaDoQuadrado);


        double a4 = sc.nextDouble();
        double b4 = sc.nextDouble();
        double c4 = sc.nextDouble();

        double areaDoRetangulo = b * a;
        System.out.printf("A área do retângulo é = %.3f\n", areaDoRetangulo);


        sc.close();
    }
}












