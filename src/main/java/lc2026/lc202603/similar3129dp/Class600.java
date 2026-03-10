package lc2026.lc202603.similar3129dp;

public class Class600 {

    public static void main(String[] args) {

    }

    public static int findIntegers(int n) {
        int times = 4, cnt = 0;
        while (times <= n) {
            cnt++;
            times *= 2;
        }
        return (n + 1) - cnt;
    }

}
