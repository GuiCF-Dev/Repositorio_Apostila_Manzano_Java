public class L05G {
    public static void main(String[] args) {
        int potencia = 1;
        for (int i = 0; i <= 15; i++) {
            System.out.println("3^" + i + " = " + potencia);
            potencia *= 3;
        }
    }
}
