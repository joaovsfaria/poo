import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);

        System.out.println("Entre com a npa: ");

        int npa = teclado.nextInt();

        if (npa >= 60 ) {
            System.out.println("Aluno aprovado!");
        } else if (npa > 30) {
            System.out.println("Aluno de recuperação!");
        } else {
            System.out.println("Aluno reprovado!");
        }
    }
}