package sep;

public class Race10024 {

    public static void main(String[] args) {
        System.out.println(deleteString("aaabaab"));
    }

    public static int deleteString(String s) {
        int ans = process(s, 0, 1);
        return ans;
    }
    //
    public static int process(String s, int i, int len) {
        return -1;
    }

    public static int deleteString2(String s) {
        String s2 = s;
        int ans = 0;
        int i = 0;
        outer:
        while (i < s.length()) {
            int len = (s.length() - i) / 2;
            while (len > 0) {
                String sub = s.substring(i, i + len);
                if (s.indexOf(sub+sub)>=0) {
                    ans++;
                    s = s.substring(0, i) + s.substring(i+len);
                } else {
                    if (len == 1) {
                        break outer;
                    }
                }
                len--;
            }
            if (s.length() == 1) {
                break outer;
            }
        }
        if (s.length() > 0) {
            ans++;
        }

        int ans2 = 0;
        i = 0;
        while (i < s2.length()) {
            int len = 1;
            while (len < s2.length()) {
                String sub = s2.substring(i, i + len);
                if (s2.indexOf(sub+sub)>=0) {
                    ans2++;
                    s2 = s2.substring(0, i) + s2.substring(i+len);
                }
                len++;
            }
            if (s2.length() == 1) {
                break;
            }
        }
        if (s2.length() > 0) {
            ans2++;
        }
        ans = Math.max(ans, ans2);
        return ans;
    }


}
