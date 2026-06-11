package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class Pecas {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Informe o código da primeira peça: ");
        int codigoDePecas = sc.nextInt();

        System.out.println("Informe a quantidade de primeiras peças comprada: ");
        int numeroDePecas = sc.nextInt();

        System.out.println("Nos informe o valor unitário envolvido nessa primeira compra de peças: ");
        double valorDaPeca = sc.nextDouble();


        System.out.println("Informe o código da segunda peça: ");
        int codigoDePecas2 = sc.nextInt();

        System.out.println("Informe a quantidade comprada de segundas peças: ");
        int numeroDePecas2 = sc.nextInt();

        System.out.println("Nos informe o valor unitário envolvido nessa segunda compra de peças: ");
        double valorDaPeca2 = sc.nextDouble();


        double valor = numeroDePecas * valorDaPeca;
        double valor2 = numeroDePecas2 * valorDaPeca2;
        System.out.printf("O valor a ser pago pela primeira peça é de: R$ %.2f\n", valor);
        System.out.printf("O valor a ser pago pela segunda peça é de: R$ %.2f\n\n", valor2);

        double total = valor + valor2;
        System.out.printf("O total pelas duas compras de peças é no valor de: R$ %.2f", total);


        sc.close();
    }
}
