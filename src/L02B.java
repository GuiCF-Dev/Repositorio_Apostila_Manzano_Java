import java.util.Scanner;

public class L02B {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero = teclado.nextInt();
        long modulo = numero;
        if (modulo < 0) {
            modulo = modulo * -1;
        }
        System.out.println(modulo);
    }
}
