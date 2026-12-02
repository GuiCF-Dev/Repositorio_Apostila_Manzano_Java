import java.util.Scanner;

public class L01E {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double valor = teclado.nextDouble();
        double taxa = teclado.nextDouble();
        double tempo = teclado.nextDouble();
        System.out.println(valor + valor * taxa / 100 * tempo);
    }
}
