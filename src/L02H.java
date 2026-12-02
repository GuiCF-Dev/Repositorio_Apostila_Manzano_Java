import java.util.Scanner;

public class L02H {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a = teclado.nextInt();
        int b = teclado.nextInt();
        int c = teclado.nextInt();
        int d = teclado.nextInt();
        int e = teclado.nextInt();
        int maior = a;
        int menor = a;
        if (b > maior) {
            maior = b;
        }
        if (b < menor) {
            menor = b;
        }
        if (c > maior) {
            maior = c;
        }
        if (c < menor) {
            menor = c;
        }
        if (d > maior) {
            maior = d;
        }
        if (d < menor) {
            menor = d;
        }
        if (e > maior) {
            maior = e;
        }
        if (e < menor) {
            menor = e;
        }
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}
