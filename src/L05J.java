public class L05J {
    public static void main(String[] args) {
        for (int i = 10; i <= 100; i += 10) {
            double fahrenheit = (9 * i + 160) / 5.0;
            System.out.println(i + " °C = " + fahrenheit + " °F");
        }
    }
}
