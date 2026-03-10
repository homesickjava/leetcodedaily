package nov.weekly;

public class Class326 {

    public static void main(String[] args) {
        System.out.println(isPowerOfThree2(6));
    }

    public static boolean isPowerOfThree2(int n) {
        while (n != 0 && n % 3 == 0) {
            n /= 3;
        }
        return n == 1;
    }

    public static boolean isPowerOfThree(int n) {
        if (n == 1)
            return true;
        if (n <= 0 || n % 3 != 0)
            return false;
        long k = 3;
        if (n == k)
            return true;
        while (n > k) {
            k *= 3;
            if (n == k)
                return true;
            if (3 * k > Integer.MAX_VALUE)
                return false;
        }
        return false;
    }

}
