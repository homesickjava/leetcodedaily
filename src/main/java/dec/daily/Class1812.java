package dec.daily;

public class Class1812 {

    public static void main(String[] args) {
        System.out.println(squareIsWhite("c7"));
    }

    public static boolean squareIsWhite(String coordinates) {
        int k = (coordinates.charAt(0) - 'a') + Integer.parseInt(String.valueOf(coordinates.charAt(1))) + 1;
        return k % 2 == 1;
    }

}
