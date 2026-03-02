import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int horas = 3;

        System.out.println("Entre com a QTD da primeira hora: ");
        int primeiraHora = teclado.nextInt();

        System.out.println("Entre com a QTD da segunda hora: ");
        int segundaHora = teclado.nextInt();;
        System.out.println("Entre com a QTD da terceira hora: ");
        int terceiraHora = teclado.nextInt();;

        int soma = primeiraHora + segundaHora + terceiraHora;
        double media = (double)soma / horas;


        System.out.println("Total: " + soma);
        System.out.println("Media: " + media);

    }
}