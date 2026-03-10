package lingshentidan.dp.simple1;

public class Class2466 {

    public static void main(String[] args) {
        System.out.println(countGoodStrings(1, 100000, 1, 1));
    }

    public static int countGoodStrings(int low, int high, int zero, int one) {
        int MOD = 1000000007;
        int[] dp = new int[high + 1];
        dp[0] = 1;
        for (int i = 1; i <= high; i++) {
            if (zero <= i) {
                dp[i] = (dp[i] + dp[i - zero]) % MOD;
            }
            if (one <= i) {
                dp[i] = (dp[i] + dp[i - one]) % MOD;
            }
        }
        int sum = 0;
        for (int i = low; i <= high; i++) {
            sum = (sum + dp[i]) % MOD;
        }
        return sum;
    }


}
