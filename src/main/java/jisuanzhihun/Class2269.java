package jisuanzhihun;

public class Class2269 {

    public static void main(String[] args) {
        System.out.println(divisorSubstrings(240, 2));
    }

    public static int divisorSubstrings(int num, int k) {
        int l = 0, r = l + k;
        String s = String.valueOf(num);
        int res = 0;
        while (l < r && r <= s.length()) {
            int p = Integer.parseInt(s.substring(l,r));
            if (p != 0 && num % p == 0) {
                res++;
            }
            l++;r++;
        }
        return res;
    }

}
