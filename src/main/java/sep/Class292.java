package sep;

public class Class292 {

    public static void main(String[] args) {
        System.out.println(canWinNim(1));
    }

    public static boolean canWinNim(int n) {
        return n % (3 + 1) != 0 ? true : false;
    }
}
