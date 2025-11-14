package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 14.2F, fahrenheitFloat = 150;
        double celsiusDouble = 14.2, fahrenheitDouble = 150;
        fahrenheitFloat = celsiusFloat * (9f/ 5f ) + 32;
        fahrenheitDouble = celsiusDouble * (9d/ 5d) + 32;

        System.out.println("Float : " + (float)fahrenheitFloat);
        System.out.println("Double : " + (double)fahrenheitDouble);
    }
}
