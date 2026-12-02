import java.util.Scanner;

public class L02E {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double a = teclado.nextDouble();
        double b = teclado.nextDouble();
        double c = teclado.nextDouble();
        double delta = b * b - 4 * a * c;
        if (a != 0 && delta >= 0) {
            double raiz1 = (-b + Math.sqrt(delta)) / (2 * a);
            double raiz2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println(raiz1);
            System.out.println(raiz2);
        } else {
            System.out.println("Não é possível calcular as raízes reais.");
        }
    }
}
