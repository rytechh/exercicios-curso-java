package exercicioscurso;

import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Scanner;

public class Bissexto {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Escolha um ano aleatorio. ");
        int ano = sc.nextInt();

        GregorianCalendar cal = new GregorianCalendar();
        System.out.println(cal.isLeapYear(ano));


        sc.close();

    }
}
