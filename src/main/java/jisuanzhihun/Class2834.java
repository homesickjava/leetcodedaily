package jisuanzhihun;

public class Class2834 {

    public static void main(String[] args) {
        System.out.println(minimumPossibleSum(39636, 49035));
    }

    public static int minimumPossibleSum2(int n, int target) {
        final int MOD = (int) 1e9 + 7;
        int m = target / 2;
        if (n <= m) {
            return (int) ((long) (1 + n) * n / 2 % MOD);
        }
        return (int) (((long) (1 + m) * m / 2 +
                ((long) target + target + (n - m) - 1) * (n - m) / 2) % MOD);
    }


    public static int minimumPossibleSum(int n, int target) {
        int MOD = (int) 1e9 + 7;
        if (n == 1) return 1;
        int m = target / 2;
        if (n <= m) {
            return (int) ((long)((1 + n) * n / 2) % MOD);
        } else {
            return (int) (((long)(1 + m) * m / 2 +
                    ((long) target + target + (n - m) - 1) * (n - m) / 2) % MOD);
        }
    }
}
