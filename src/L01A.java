import java.util.Scanner;

public class L01A {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double celsius = teclado.nextDouble();
        System.out.println((9 * celsius + 160) / 5);
    }
}
