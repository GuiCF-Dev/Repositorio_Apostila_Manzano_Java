import java.util.Scanner;

public class L03I {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double soma = 0;
        int i = 1;
        while (i <= 10) {
            soma += teclado.nextDouble();
            i++;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + soma / 10);
    }
}
