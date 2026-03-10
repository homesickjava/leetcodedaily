package august.daily;

public class Class231 {

    public static void main(String[] args) {
        System.out.println(Math.pow(2, 32));
        System.out.println(isPowerOfTwo(-2147483648));
    }

    public static boolean isPowerOfTwo(int n) {
        if (n < 0)
            return false;
        String s = Integer.toBinaryString(n);
//        return s.charAt(0) == '1' && s.substring(1).equals("0".repeat(s.length() - 1));
        return false;
    }


}
