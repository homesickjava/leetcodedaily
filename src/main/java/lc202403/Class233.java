package lc202403;

public class Class233 {

    public static void main(String[] args) {
        System.out.println(countDigitOne(999));
    }

    public static int countDigitOne(int n) {
        int ans = 0;
        int z2999 = 300;
        for (int i = 0; i <= n; i++) {
            char[] arr = String.valueOf(i).toCharArray();
            for (char c : arr) {
                if (c == '1') {
                    ans++;
                }
            }
        }
        return ans;
    }
}
