package lc202408;

import java.util.Stack;

public class dw0831 {

    public static void main(String[] args) {
//        int num1 = 987, num2 = 879, num3 = 798;
//        System.out.println(generateKey(num1, num2, num3));

//        String s = "mxz"; int k = 3;
//        System.out.println(stringHash(s, k));

//        int n = 3, k = 5;
//        System.out.println(countGoodIntegers(n, k));


    }

    public static long minDamage(int power, int[] damage, int[] health) {
        int rest = 0;
        for (int k : damage) rest += k;
        boolean ocp[] = new boolean[damage.length];
        return process(0, damage, health, power, rest, ocp);
    }
    static long min = Long.MAX_VALUE;
    public static long process(int i, int[] damage, int[] health, int power, int rest, boolean ocp[]) {
        int harm = 0;
        for ( i = 0; i < ocp.length; i++) {
            if (!ocp[i]) {
                int firtseconds = health[i] / power == 0 ? health[i] / power : health[i] / power + 1;
                harm = firtseconds * rest;
                rest -= damage[i];
                min = harm + process(i, damage, health, power, rest, ocp);
                ocp[i] = true;
            }
        }
        min = Math.min(min, 0);
        return min;
    }

    public static long countGoodIntegers(int n, int k) {
        long cnt = 0;
        String s = repeat("9", n);
        Long num = Long.parseLong(s);
        outer:
        for (long i = 1; i <= num; i++) {
            if (i % k == 0) {
                String hw = String.valueOf(i);
                int mid = hw.length() / 2;
                int t = 0;
                while (t <= mid) {
                    if (hw.charAt(t) == hw.charAt(hw.length() - 1 - t)) {
                        t++;
                    } else {
                        continue outer;
                    }
                }
                System.out.println(i);
                cnt++;
            }
        }
        return cnt;
    }

    public static String stringHash(String s, int k) {
        s = s.toLowerCase();
        int N = s.length();
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < N; i+=k) {
            int j = i;
            int c = 0;
            while (j < i + k) {
                c += (s.charAt(j) - 'a');
                j++;
            }
            result.append((char) (c % 26 + 'a'));
        }
        return result.toString();
    }



    public static int generateKey(int num1, int num2, int num3) {
        String s1 = String.valueOf(num1);
        String s2 = String.valueOf(num2);
        String s3 = String.valueOf(num3);
        int N = Math.max(s1.length(), Math.max(s2.length(), s3.length()));
        if (s1.length() < N) s1 = repeat("0",N - s1.length()) + s1;
        if (s2.length() < N) s2 = repeat("0",N - s2.length()) + s2;
        if (s3.length() < N) s3 = repeat("0",N - s3.length()) + s3;
        StringBuilder sb = new StringBuilder();
        for (int i = N - 1; i >= 0; i--) {
            int k = Math.min(s1.charAt(i), Math.min(s2.charAt(i), s3.charAt(i)));
            sb.append((char) k);
        }
        return Integer.parseInt(sb.reverse().toString());
    }

    public static String repeat(String s, int cnt) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cnt; i++) {
            sb.append(s);
        }
        return sb.toString();
    }



}
