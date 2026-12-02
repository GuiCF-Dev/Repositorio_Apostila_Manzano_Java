public class L05I {
    public static void main(String[] args) {
        int atual = 1;
        int proximo = 1;
        for (int i = 1; i <= 15; i++) {
            System.out.println(atual);
            int soma = atual + proximo;
            atual = proximo;
            proximo = soma;
        }
    }
}
