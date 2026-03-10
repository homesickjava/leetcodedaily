package sep;

public class Class294 {

    public static void main(String[] args) {
        System.out.println(canWin("+"));
    }

    public static boolean canWin(String currentState) {
        if (currentState.length() == 1) {
            return false;
        }
        String arr[] = currentState.split("-");
        int count = 0;
        int zero2 = 0;
        for (String s : arr) {
            int n = s.length();
            if (n < 4) {
                count += 1;
            } else {
                if (n % 2 == 0) {
                    zero2++;
                }
            }
        }
        return count % 2 != 0;
    }

}
