import java.util.Scanner;

public class L02L {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String nome = teclado.nextLine();
        String sexo = teclado.nextLine();
        if (sexo.equalsIgnoreCase("M") || sexo.equalsIgnoreCase("masculino")) {
            System.out.println("Ilmo Sr. " + nome);
        } else if (sexo.equalsIgnoreCase("F") || sexo.equalsIgnoreCase("feminino")) {
            System.out.println("Ilma Sra. " + nome);
        }
    }
}
