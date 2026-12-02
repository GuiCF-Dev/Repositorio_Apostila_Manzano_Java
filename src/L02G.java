import java.util.Scanner;

public class L02G {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a = teclado.nextInt();
        int b = teclado.nextInt();
        int c = teclado.nextInt();
        int d = teclado.nextInt();
        if (a % 2 == 0 && a % 3 == 0) {
            System.out.println(a);
        }
        if (b % 2 == 0 && b % 3 == 0) {
            System.out.println(b);
        }
        if (c % 2 == 0 && c % 3 == 0) {
            System.out.println(c);
        }
        if (d % 2 == 0 && d % 3 == 0) {
            System.out.println(d);
        }
    }
}
