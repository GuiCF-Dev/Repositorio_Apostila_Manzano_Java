import java.util.Scanner;

public class L01F {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String a = teclado.nextLine();
        String b = teclado.nextLine();
        String aux = a;
        a = b;
        b = aux;
        System.out.println("A: " + a);
        System.out.println("B: " + b);
    }
}
