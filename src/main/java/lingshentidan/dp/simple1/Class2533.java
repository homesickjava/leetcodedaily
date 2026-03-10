package lingshentidan.dp.simple1;

public class Class2533 {

    public static void main(String[] args) {
        System.out.println(goodBinaryStrings(2, 3, 1, 2));
    }

    public static int goodBinaryStrings(int minLength, int maxLength, int oneGroup, int zeroGroup) {
        int MOD = 1000000007;
        int[] dp = new int[maxLength + 1];
        dp[0] = 1;
        int P = maxLength / oneGroup;
        int Q = maxLength / zeroGroup;
        for (int i = 1; i <= maxLength; i++) {
            if (oneGroup <= i) {
                for (int p = 1; p <= P && i - oneGroup * p >= 0; p++) {
                    dp[i] = (dp[i] + dp[i - oneGroup * p]) % MOD;
                }
            }
            if (zeroGroup <= i) {
                for (int q = 1; q <= Q && i - zeroGroup * q >= 0; q++) {
                    dp[i] = (dp[i] + dp[i - zeroGroup * q]) % MOD;
                }
            }
        }
        return (int) dp[maxLength];
    }


}
