import java.util.Scanner;

public class L01L {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        System.out.println(a * a + b * b + c * c);
    }
}
