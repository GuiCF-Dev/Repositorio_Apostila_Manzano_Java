import java.util.Scanner;

public class L04F {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double soma = 0;
        double numero;
        int quantidade = 0;
        do {
            numero = teclado.nextDouble();
            if (numero >= 0) {
                soma += numero;
                quantidade++;
            }
        } while (numero >= 0);
        System.out.println("Soma: " + soma);
        System.out.println("Quantidade: " + quantidade);
        if (quantidade > 0) {
            System.out.println("Média: " + soma / quantidade);
        } else {
            System.out.println("Média indisponível");
        }
    }
}
