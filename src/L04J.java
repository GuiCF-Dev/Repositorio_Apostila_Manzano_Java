import java.util.Scanner;

public class L04J {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int dividendo = teclado.nextInt();
        int divisor = teclado.nextInt();
        if (divisor == 0) {
            System.out.println("Divisão por zero");
        } else {
            long resto = Math.abs((long) dividendo);
            long passo = Math.abs((long) divisor);
            long quociente = 0;
            if (resto >= passo) {
                do {
                    resto -= passo;
                    quociente++;
                } while (resto >= passo);
            }
            if ((dividendo < 0 && divisor > 0) || (dividendo > 0 && divisor < 0)) {
                quociente = -quociente;
            }
            System.out.println(quociente);
        }
    }
}
