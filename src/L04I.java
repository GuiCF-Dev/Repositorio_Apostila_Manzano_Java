import java.util.Scanner;

public class L04I {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int menor = 0;
        int maior = 0;
        boolean leuValor = false;
        int numero;
        do {
            numero = teclado.nextInt();
            if (numero >= 0) {
                if (!leuValor || numero < menor) {
                    menor = numero;
                }
                if (!leuValor || numero > maior) {
                    maior = numero;
                }
                leuValor = true;
            }
        } while (numero >= 0);
        if (leuValor) {
            System.out.println("Maior: " + maior);
            System.out.println("Menor: " + menor);
        } else {
            System.out.println("Nenhum valor informado.");
        }
    }
}
