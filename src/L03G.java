public class L03G {
    public static void main(String[] args) {
        int atual = 1;
        int proximo = 1;
        int i = 1;
        while (i <= 15) {
            System.out.println(atual);
            int soma = atual + proximo;
            atual = proximo;
            proximo = soma;
            i++;
        }
    }
}
