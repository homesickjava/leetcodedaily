package lc2026.lc202603.similar3129dp;

public class Class3129 {

    public static void main(String[] args) {
        System.out.println(numberOfStableArrays(3,3,2));
    }

    public static int numberOfStableArrays(int zero, int one, int limit) {
        //构建动态方程dp[i][j][k]
        int[][][] dp = new int[zero + 1][one + 1][2];
        int MOD = 1000000007;
        //如果全是0
        for(int i = 1; i <= Math.min(zero, limit); i++) {
            dp[i][0][0] = 1;
        }
        //如果全是1
        for(int i = 1; i <= Math.min(one, limit); i++) {
            dp[0][i][1] = 1;
        }
        for(int i = 0; i <= zero; i++) {
            for(int j = 0; j <= one; j++) {
                if(i == 0 && j == 0) continue;
                // 以 0 结尾：尾部是长度 k 的 0 块，只能从以 1 结尾的状态转过来
                long add0 = 0l;
                for (int k = 1; k <= limit && i - k >= 0; k++) {
                    add0 += dp[i - k][j][1];
                    if (add0 > MOD) add0 -= MOD;
                }
                dp[i][j][0] = (int)((dp[i][j][0] + add0) % MOD);

                // 以 1 结尾：尾部是长度 k 的 1 块，只能从以 0 结尾的状态转过来
                long add1 = 0l;
                for (int k = 1; k <= limit && j - k >= 0; k++) {
                    add1 += dp[i][j - k][0] % MOD;
                    if (add1 > MOD) add1 -= MOD;
                }
                dp[i][j][1] = (int)((dp[i][j][1] + add1) % MOD);
            }
        }
        return (int)(((long)dp[zero][one][0] + (long)dp[zero][one][1]) % MOD);
    }

}
