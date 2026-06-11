package programa;

interface OperacaoMatematica{
    int soma(int a, int b);
}

public  class LambdaApplication {
    public static void main(String[] args) {

        OperacaoMatematica soma = new OperacaoMatematica() {
            @Override
            public int soma(int a, int b) {
                return a + b;
            }
        };

        OperacaoMatematica somaFL = (a, b) -> a + b;

        System.out.println(somaFL.soma(10, 20));

    }
}
