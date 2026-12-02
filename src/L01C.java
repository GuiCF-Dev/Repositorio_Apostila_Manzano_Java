import java.util.Scanner;

public class L01C {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double raio = teclado.nextDouble();
        double altura = teclado.nextDouble();
        System.out.println(Math.PI * raio * raio * altura);
    }
}
