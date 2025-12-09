void main() {
}
public class Camiseta {
    private String nome;
    private String tamanho;
    private String cor;
    private double preco;

    public Camiseta(String nome, String tamanho, String cor, double preco) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.cor = cor;
        this.preco = preco;
    }


    public String getNome() {
        return nome;
    }

    public String getTamanho() {
        return tamanho;
    }


    public String getCor() {
        return cor;
    }

    public double getPreco() {
        return preco;
    }


    public void exibirDetalhes() {
        System.out.println("--- Detalhes da Camiseta ---");
        System.out.println("Nome: " + nome);
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Cor: " + cor);
        System.out.println("Preço Base: R$ " + String.format("%.2f", preco));
    }


    public double calcularDesconto() {
        return preco;
    }
}


    public class CamisetaSimples extends Camiseta {
    private String tecido;
        private double preco;


        public CamisetaSimples(String nome, String tamanho, String cor, double preco, String tecido) {

        super(nome, tamanho, cor, preco);
        this.tecido = tecido;
    }

    public String getTecido() {
        return tecido;
    }


    @Override
    public double calcularDesconto() {
        double precoBase = getPreco();

        return precoBase * 0.90;
    }


    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tipo: Simples");
        System.out.println("Tecido: " + tecido);
        System.out.println("Preço com Desconto (10%): R$ " + String.format("%.2f", calcularDesconto()));
    }

        public double getPreco() {
            return preco;
        }

        public void setPreco(double preco) {
            this.preco = preco;
        }
    }

CamisetaSimples simples= new CamisetaSimples(
        "Básica Lisa", "M", "Branca", 50.00, "Algodão Penteado"
);








