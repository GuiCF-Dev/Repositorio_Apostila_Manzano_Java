public class L03H {
    public static void main(String[] args) {
        int i = 10;
        while (i <= 100) {
            double fahrenheit = (9 * i + 160) / 5.0;
            System.out.println(i + " °C = " + fahrenheit + " °F");
            i += 10;
        }
    }
}
