public class L03E {
    public static void main(String[] args) {
        int potencia = 1;
        int i = 0;
        while (i <= 15) {
            System.out.println("3^" + i + " = " + potencia);
            potencia *= 3;
            i++;
        }
    }
}
