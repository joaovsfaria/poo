public class Main {
    public static void main(String[] args) {
        var valorInteira = 30;
        var valorMeia = 15;
        var qtdVendidaInteira = 8;
        var qtdVendidaMeia = 5;

        var totalVendidoInteira =  (valorInteira * qtdVendidaInteira);
        var totalVendidoMeia = (valorMeia * qtdVendidaMeia);
        var totalVendido = totalVendidoInteira + totalVendidoMeia;
        var media = (totalVendidoInteira + totalVendidoMeia) / (qtdVendidaInteira + qtdVendidaMeia);

        System.out.println("Total vendido inteira: " + totalVendidoInteira);
        System.out.println("Total vendido meia: " + totalVendidoMeia);
        System.out.println("Total vendido: " + totalVendido);
        System.out.println("Media do valor dos ingressos: " + media);

    }
}