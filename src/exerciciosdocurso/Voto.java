package exerciciosdocurso;

import java.util.Scanner;

public class Voto {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        {

            System.out.println("Digite a sua idade aqui: ");
            int idade = sc.nextInt();

            String resultadoIdade = (idade >= 16) ? "PERMITIDO" : "NEGADO";

            System.out.println(resultadoIdade);


        }





        sc.close();
    }
}
