import java.util.Scanner;

public class L05H {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double base = teclado.nextDouble();
        int expoente = teclado.nextInt();
        double potencia = 1;
        long vezes = expoente;
        if (vezes < 0) {
            vezes = -vezes;
        }
        for (long i = 1; i <= vezes; i++) {
            potencia *= base;
        }
        if (expoente < 0) {
            potencia = 1 / potencia;
        }
        System.out.println(potencia);
    }
}
