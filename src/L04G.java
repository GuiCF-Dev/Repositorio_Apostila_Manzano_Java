public class L04G {
    public static void main(String[] args) {
        int i = 1;
        do {
            int fatorial = 1;
            int fator = 1;
            do {
                fatorial *= fator;
                fator++;
            } while (fator <= i);
            System.out.println(i + "! = " + fatorial);
            i += 2;
        } while (i <= 9);
    }
}
