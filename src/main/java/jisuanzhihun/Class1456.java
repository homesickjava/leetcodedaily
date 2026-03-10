package jisuanzhihun;

import java.util.HashSet;
import java.util.Set;

public class Class1456 {

    public static void main(String[] args) {
        System.out.println(maxVowels("abciiidef", 3));
    }

    public static int maxVowels(String s, int k) {
        int r = 0;
        int cnt = 0 , max = 0;
        for (; r < k; r++) {
            cnt += contains(s.charAt(r));
        }
        max = cnt;
        for (; r < s.length(); r++) {
            cnt = cnt - contains(s.charAt(r - k)) + contains(s.charAt(r));
            max = Math.max(max, cnt);
        }
        return max;
    }

    public static int contains(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ? 1 : 0;
    }
}
