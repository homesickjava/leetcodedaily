package july.daily;

public class Class678 {

    public boolean checkValidString(String s) {
        char[] str = s.toCharArray();
        return zuo(str, 0, 0);
    }

    public static boolean zuo(char[] s, int i, int c) {
        if (i == s.length)
            return c == 0;
        if (c < 0)
            return false;
        if (s[i] == '(') {
            return zuo(s, i+1, c+1);
        } else if (s[i] == ')') {
            return zuo(s, i+1, c-1);
        } else { // *
            boolean pl = zuo(s, i + 1, c + 1);
            boolean p2 = zuo(s, i - 1, c - 1);
            boolean p3 = zuo(s, i + 1, c);
            return pl || p2 || p3;
        }
    }
}
