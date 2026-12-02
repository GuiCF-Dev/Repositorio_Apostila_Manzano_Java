import java.util.Scanner;

public class L01H {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double comprimento = teclado.nextDouble();
        double largura = teclado.nextDouble();
        double altura = teclado.nextDouble();
        System.out.println(comprimento * largura * altura);
    }
}
