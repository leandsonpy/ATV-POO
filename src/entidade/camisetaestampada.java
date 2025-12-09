void main (){

}
public class camisetaestampada{

    public camisetaestampada(String s, String g, String preta, double v, String logoPoo) {
    }

    Object getEstampada() {
        camisetaestampada estampada = null;
        return estampada;

        estampada = new camisetaestampada("Geek - Logo", "G", "Preta", 80.00, "Logo POO");


        simples.exibirDetalhes();
        System.out.println("--------------------------------");
        estampada.exibirDetalhes();


        System.out.println("\n--- Demonstração Polimórfica ---");

        camiseta c1;
        c1 = simples;
        camiseta c2;
        c2 = estampada;

        System.out.println(c1.getNome() + " com desconto (Polimórfico): R$ " + String.format("%.2f", c1.calcularDesconto()));
        System.out.println(c2.getNome() + " com desconto (Polimórfico): R$ " + String.format("%.2f", c2.calcularDesconto()));
    }
};