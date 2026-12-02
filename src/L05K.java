public class L05K {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i += 2) {
            int fatorial = 1;
            for (int fator = 1; fator <= i; fator++) {
                fatorial *= fator;
            }
            System.out.println(i + "! = " + fatorial);
        }
    }
}
