package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class OperacoesMatematicas {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);
        System.out.println("===== CALCULADORA ESCOLAR =====");
        System.out.println("Digite a primeira nota: ");
        double nota1 = sc.nextDouble();

        System.out.println("Digite a segunda nota: ");
        double nota2 = sc.nextDouble();

        System.out.println("/nEscolha a operação: ");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("Digite a sua escolha: ");
        int escolha = sc.nextInt();

        double resultado;

        switch (escolha) {
            case 1:
                resultado = nota1 + nota2;
                System.out.println("Resultado da soma: " + resultado);
                break;
            case 2:
                resultado = nota1 - nota2;
                System.out.println("Resultado da Subtração" + resultado);
                break;
            case 3:
                resultado = nota1 * nota2;
                System.out.println("Resultado da Multiplicação" + resultado);
                break;
            case 4:
                if (nota2 != 0) {
                    resultado = nota1 / nota2;
                    System.out.println("Resultado da Divisão: " + resultado);
                } else {
                    System.out.println("Erro: não é possivel dividir por zero.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
                break;

        }

        sc.close();


    }
}
