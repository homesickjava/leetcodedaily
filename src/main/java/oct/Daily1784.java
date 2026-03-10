package oct;

public class Daily1784 {

    public static void main(String[] args) {
        System.out.println(checkOnesSegment("11111111111111111111111111111111"));
    }

    public static boolean checkOnesSegment(String s) {
        int n = s.length();
        int idx = 0;
        for (idx = n - 1; idx >= 0 ; idx--) {
            if (s.charAt(idx) == '1') {
                break;
            }
        }
        s = s.substring(0, idx + 1);
        n = s.length();
        if (n >= 32) {
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '0') {
                    return false;
                }
            }
            return true;
        }
        int i = Integer.parseInt(s, 2);
        if (i == 0 || i == 1) {
            return true;
        }
        int k = 0;
        for (int j = 0; j <= idx; j++) {
            k += Math.pow(2, n - (j + 1));
        }
        if (k == i) {
            return true;
        }
        return false;
    }

}
