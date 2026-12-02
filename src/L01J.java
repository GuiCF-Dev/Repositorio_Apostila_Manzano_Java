import java.util.Scanner;

public class L01J {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double cotacao = teclado.nextDouble();
        double dolares = teclado.nextDouble();
        System.out.println(dolares * cotacao);
    }
}
