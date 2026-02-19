public class Livro {
    String titulo;
    String autor;
    int quantidade;
    double preco;

    //construtor
    public Livro(String titulo, String autor, int quantidade, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.quantidade = quantidade;
        this.preco = preco;
    }
        //metodo empresta livro
    public void emprestalivro(int quantidade){
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
        } else {
            System.out.println("Quantidade inválida");
        }
    }

    public double valorTotal() {
        double valorTotal = this.preco * this.quantidade;
        return valorTotal;
    }

    //Para Exibir as Informaçãoes do livro
    public void exibirInformacoes(){
        System.out.println("Titulo: " + this.titulo +
        "\nAutor: " + this.autor +
        "\nQuantidade: " + this.quantidade +
        "\nPreço: " + this.preco + "\nValor total: " +valorTotal()
        );
    }
    //Para devolver livro
    public void devolverlivro (int quantidade){
        if (quantidade >0 ) {
            this.quantidade += quantidade;
        }else {
            System.out.println("Devolver o livro");
        }
    }
}


