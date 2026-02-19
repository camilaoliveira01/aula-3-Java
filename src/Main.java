import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Livro garotadoLago = new Livro("Harry Potter e Pedra filosofal" ,
                 "J.K Rooling", 500, 89.90 );

        Livro AnnyFrank = new Livro("Diário de Anne Frank",
                  "Marcio Colling" , 800, 80.00);

        AnnyFrank.emprestalivro(20);
         AnnyFrank.devolverlivro(10);

         AnnyFrank.exibirInformacoes();
         garotadoLago.exibirInformacoes();


    }

}
