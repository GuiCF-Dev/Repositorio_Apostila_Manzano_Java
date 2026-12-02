import java.util.Scanner;

public class L03F {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double base = teclado.nextDouble();
        int expoente = teclado.nextInt();
        double potencia = 1;
        long vezes = expoente;
        if (vezes < 0) {
            vezes = -vezes;
        }
        long i = 1;
        while (i <= vezes) {
            potencia *= base;
            i++;
        }
        if (expoente < 0) {
            potencia = 1 / potencia;
        }
        System.out.println(potencia);
    }
}
