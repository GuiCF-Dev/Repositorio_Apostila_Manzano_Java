import java.util.Scanner;

public class L02F {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        if (a > b) {
            double aux = a;
            a = b;
            b = aux;
        }
        if (b > c) {
            double aux = b;
            b = c;
            c = aux;
        }
        if (a > b) {
            double aux = a;
            a = b;
            b = aux;
        }
        System.out.println(a + " " + b + " " + c);
    }
}
