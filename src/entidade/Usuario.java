package entidade;

public class Usuario {


    public String email;
    public String senha;


    public void logar(String email, String senha){

        System.out.println("Logando por email e senha");
    }

    public void logar(String telefone, int rg){

        System.out.println("Logando por telefone e RG");
    }
}
