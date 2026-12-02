import java.util.Scanner;

public class L01K {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double cotacao = teclado.nextDouble();
        double reais = teclado.nextDouble();
        System.out.println(reais / cotacao);
    }
}
