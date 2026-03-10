package lc2025.lc202501;

import java.util.Locale;

public class Class3019 {

    public static void main(String[] args) {
        System.out.println(countKeyChanges("aAbBcC"));
    }

    public static int countKeyChanges(String s) {
        int cnt = 0;
        s = s.toLowerCase(Locale.ROOT);
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i - 1) != s.charAt(i)) {
                cnt++;
            }
        }
        return cnt;
    }

}
