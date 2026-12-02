public class L04B {
    public static void main(String[] args) {
        int soma = 0;
        int i = 1;
        do {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        } while (i <= 500);
        System.out.println(soma);
    }
}
