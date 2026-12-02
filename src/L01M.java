import java.util.Scanner;

public class L01M {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        double soma = a + b + c;
        System.out.println(soma * soma);
    }
}
