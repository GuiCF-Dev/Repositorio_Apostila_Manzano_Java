import java.util.Scanner;

public class L01I {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int a = teclado.nextInt();
        int b = teclado.nextInt();
        long diferenca = (long) a - b;
        System.out.println(diferenca * diferenca);
    }
}
