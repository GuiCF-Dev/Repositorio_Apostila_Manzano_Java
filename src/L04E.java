import java.util.Scanner;

public class L04E {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double soma = 0;
        int i = 1;
        do {
            int numero = teclado.nextInt();
            if (numero >= 0) {
                double fatorial = 1;
                int fator = numero;
                if (fator > 1) {
                    do {
                        fatorial *= fator;
                        fator--;
                    } while (fator > 1);
                }
                soma += fatorial;
            } else {
                System.out.println("Fatorial não definido para número negativo.");
                i--;
            }
            i++;
        } while (i <= 15);
        System.out.println(soma);
    }
}
