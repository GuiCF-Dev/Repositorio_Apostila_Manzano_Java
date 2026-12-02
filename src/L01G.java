import java.util.Scanner;

public class L01G {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a = teclado.nextInt();
        int b = teclado.nextInt();
        int c = teclado.nextInt();
        int d = teclado.nextInt();
        System.out.println(a + b);
        System.out.println(a * b);
        System.out.println(a + c);
        System.out.println(a * c);
        System.out.println(a + d);
        System.out.println(a * d);
        System.out.println(b + c);
        System.out.println(b * c);
        System.out.println(b + d);
        System.out.println(b * d);
        System.out.println(c + d);
        System.out.println(c * d);
    }
}
