package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x = true, y = true, a = true, b = true, c = true;
        int input = 1;

        if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }

        if (input==10 || input == 1){
            y = true;
        } else {
            y = false;
        }

        a = x && y;
        b = (x || (x != y));
        c = !y;


        System.out.printf(" x = %b,%n y = %b,%n a = %b,%n b = %b,%n c = %b", x, y, a, b, c);
    }

}
