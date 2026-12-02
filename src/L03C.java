public class L03C {
    public static void main(String[] args) {
        int soma = 0;
        int i = 1;
        while (i <= 500) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }
        System.out.println(soma);
    }
}
