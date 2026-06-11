package exerciciosdocurso;

import java.util.Locale;

public class Formatacao {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double preco = 130.60;
        int idade = 22;
        String nome = "Raian";


        System.out.printf("%.2f\n", preco);
        System.out.printf("%.4f\n\n", preco);

        System.out.printf("O preço dessa mercadoria é: %.2f Reais\n", preco);
        System.out.printf("Idade é: %d\n", idade);
        System.out.printf("O nome é: %s\n\n", nome);

        System.out.printf("O preço dessa mercadoria é de R$%.2f e o nome do nosso cliente é %s e ele tem %d anos de idade", preco, nome, idade);


    }
}
