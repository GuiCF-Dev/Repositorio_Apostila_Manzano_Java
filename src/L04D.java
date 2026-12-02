public class L04D {
    public static void main(String[] args) {
        double total = 0;
        double graos = 1;
        int i = 1;
        do {
            total += graos;
            graos *= 2;
            i++;
        } while (i <= 64);
        System.out.println(total);
    }
}
