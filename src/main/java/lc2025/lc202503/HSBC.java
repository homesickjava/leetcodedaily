package lc2025.lc202503;

public class HSBC {
    private static final int MOD = 1000000007;

    public static void main(String[] args) {
        long S = 2; // 示例值
        long N = 3;   // 示例值
        long M = 4;   // 示例值

        long result = calculateModuloPower(S, N, M);
        System.out.println("Result: " + result);
    }

    // 计算 (S^N mod 10)^M mod 1000000007
    public static long calculateModuloPower(long S, long N, long M) {
        // 计算 S^N mod 10
        long sPowNMod10 = fastPow(S, N, 10);

        // 计算 (sPowNMod10)^M mod 1000000007
        long result = fastPow(sPowNMod10, M, MOD);

        return result;
    }

    // 快速幂算法，计算 base^exp mod mod
    private static long fastPow(long base, long exp, long mod) {
        long result = 1;
        base = base % mod;

        while (exp > 0) {
            // 如果 exp 是奇数，乘上当前的 base
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            // exp 右移一位，base 自乘
            exp = exp >> 1;
            base = (base * base) % mod;
        }

        return result;
    }
}