import java.util.Scanner;

public class L02K {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int numero = teclado.nextInt();
        if (numero <= 3) {
            System.out.println(numero);
        }
    }
}
