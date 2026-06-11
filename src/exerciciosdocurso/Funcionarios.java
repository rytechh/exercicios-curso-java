package exerciciosdocurso;

import java.util.Locale;
import java.util.Scanner;


import javax.swing.JOptionPane;

public class Funcionarios {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        //System.out.println("Digite o seu número de registro: ");

        int register = Integer.parseInt(JOptionPane.showInputDialog("Digite o seu numero de registro: "));

        // System.out.println("Digite as suas horas totais trabalhadas: ");
        double workHours = Double.parseDouble(JOptionPane.showInputDialog("Digite as suas horas totais trabalhadas: "));

        // System.out.println("Digite o valor da sua hora: ");
        double valueHours = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor da sua hora aqui: "));


        double salario = workHours * valueHours;

       // mudei do printF para JOptionpane a quesitos de estudo...

        String.format("Numero de registro do funcionario é: %d", register);
        JOptionPane.showMessageDialog(null, register);


        String.format("o seu salario é de: R$%.2f", salario);
        JOptionPane.showMessageDialog(null, salario);


        sc.close();
    }
}
