import java.util.Scanner;

public class L02A {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a = teclado.nextInt();
        int b = teclado.nextInt();
        if (a > b) {
            System.out.println((long) a - b);
        } else {
            System.out.println((long) b - a);
        }
    }
}
