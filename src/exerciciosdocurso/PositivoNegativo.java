package exerciciosdocurso;


import java.util.Scanner;

public class PositivoNegativo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero aqui: ");
        double numero = sc.nextDouble();

        if (numero > 0) {
            System.out.println("O numero é positivo");
        } else if (numero < 0) {
            System.out.println("O numero é negativo");
        } else {
                System.out.println("O numero é zero");
            }

            sc.close();
        }


    }