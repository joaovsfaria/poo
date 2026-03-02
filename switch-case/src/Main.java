import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int alunos = teclado.nextInt();

        switch (alunos) {
            case 10, 20:
                System.out.println("l-6");
                break;
            case 30:
                System.out.println("l-5");
                break;
            default:
                System.out.println("Default");

        }
    }
}