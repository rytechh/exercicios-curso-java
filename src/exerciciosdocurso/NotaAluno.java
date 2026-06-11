package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;

public class NotaAluno {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        System.out.println("Qual a sua nota: ");
        double nota = sc.nextDouble();

        if (nota >= 7.0 && nota < 10.1) {
            System.out.println("APROVADO!");
    } else if (nota < 7.0) {
            System.out.println("REPROVADO!");
        } else {
            System.out.println("Esse numero não é válido");
        }




        sc.close();
    }
}
