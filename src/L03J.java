public class L03J {
    public static void main(String[] args) {
        int soma = 0;
        int quantidade = 0;
        int i = 50;
        while (i <= 70) {
            soma += i;
            quantidade++;
            i += 2;
        }
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + (double) soma / quantidade);
    }
}
