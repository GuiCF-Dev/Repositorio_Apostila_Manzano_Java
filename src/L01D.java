import java.util.Scanner;

public class L01D {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double tempo = teclado.nextDouble();
        double velocidade = teclado.nextDouble();
        double distancia = tempo * velocidade;
        System.out.println("Velocidade: " + velocidade);
        System.out.println("Tempo: " + tempo);
        System.out.println("Distância: " + distancia);
        System.out.println("Litros: " + distancia / 12);
    }
}
