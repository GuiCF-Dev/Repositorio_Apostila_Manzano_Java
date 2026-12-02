import java.util.Scanner;

public class L03A {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero = teclado.nextInt();
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + numero * i);
            i++;
        }
    }
}
