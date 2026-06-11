package exercicioscurso;

import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==== GERADOR DE SENHAS ====");
        System.out.println("Digite o tamanho da senha que voce deseja gerar (1 a 8): ");

        int tamanho = sc.nextInt();

        if (tamanho < 1 || tamanho < 8) {
            System.out.println("Erro: a senha deve ser entre 1 a 8 caracteres.");
            sc.close();
            return;
        }

        String senhaGerada = gerarSenha (tamanho);
        System.out.println("Senha gerada: " + senhaGerada);


        sc.close();
    }
}


// andom() * caracteres.length());
//            senha.append(caracteres.cha   }
//
//        public static String gerarSenha (int tamanho) {
//            String caracteres = "abcdefghijklmnopqrstuvwxyz1234567890";
//            String builder senha = new StringBuilder();
//
//            for (int i = 0; i < tamanho; i++) {
//
//                int index = (int) (Math.rrAt(index));
//
//        }
//
//        return gerarSenha.toString();
//    }