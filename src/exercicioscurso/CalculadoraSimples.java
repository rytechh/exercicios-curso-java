package exercicioscurso;

import java.util.Locale;
import java.util.Scanner;

public class CalculadoraSimples {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Digite seu primeiro numero");
        int x = sc.nextInt();

        System.out.println("Digite seu segundo numero");
        int y = sc.nextInt();


        System.out.println("Escolha uma de nossas 4 operações, por favor. ");
        System.out.println("1- SOMA ");
        System.out.println("2- SUBTRAÇÃO ");
        System.out.println("3- MULTIPLICAÇÃO ");
        System.out.println("4- DIVISÃO ");
        System.out.println("Digite um numero de 1 a 4, por favor. ");

        int escolha = sc.nextInt();

        double resultado;


        switch (escolha) {
            case 1:
                resultado = x + y;
                System.out.println("O resultado entre esses dois numeros é de: " + resultado);
                break;
            case 2:
                resultado = x - y;
                System.out.println("O resultado entre esses dois numeros é de: " + resultado);
                break;
            case 3:
                resultado = x * y;
                System.out.println("O resultado entre esses dois numeros é de: " + resultado);
                break;
            case 4:
                if (y != 0) {
                    resultado = x / y;
                    System.out.println("Resultado da operação entre esses dois números é = " + resultado);
                } else {
                    System.out.println("ERROR!!! Não é possivel dividir por zero!! ");
                }
                break;
            default:
                System.out.println("Opção invalida! ");
                break;

        }


        sc.close();

    }
}