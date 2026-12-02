import java.util.Scanner;

public class L03K {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double total = 0;
        String resposta = "SIM";
        while (!resposta.equalsIgnoreCase("NAO")) {
            System.out.println("Nome do cômodo:");
            String nome = teclado.nextLine();
            System.out.println("Largura e comprimento:");
            double largura = teclado.nextDouble();
            double comprimento = teclado.nextDouble();
            teclado.nextLine();
            double area = largura * comprimento;
            total += area;
            System.out.println(nome + ": " + area);
            System.out.println("Deseja continuar? (SIM/NAO)");
            resposta = teclado.nextLine();
        }
        System.out.println("Área total: " + total);
    }
}
