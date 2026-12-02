import java.util.Scanner;

public class L02D {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double nota1 = teclado.nextDouble();
        double nota2 = teclado.nextDouble();
        double nota3 = teclado.nextDouble();
        double nota4 = teclado.nextDouble();
        double media = (nota1 + nota2 + nota3 + nota4) / 4;
        if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Nota do exame:");
            double exame = teclado.nextDouble();
            media = (media + exame) / 2;
            if (media >= 5) {
                System.out.println("Aprovado em exame");
            } else {
                System.out.println("Reprovado");
            }
        }
        System.out.println("Média: " + media);
    }
}
