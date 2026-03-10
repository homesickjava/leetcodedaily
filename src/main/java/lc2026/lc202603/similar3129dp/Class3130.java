package lc2026.lc202603.similar3129dp;

import java.math.BigInteger;

public class Class3130 {

    public static void main(String[] args) {
        System.out.println(numberOfStableArrays(22, 16, 62));
    }

    public static int numberOfStableArrays(int zero, int one, int limit) {
        int MOD = 1000000007;
        int min = Math.min(zero, one), max = Math.max(zero, one);
        if (max > (min + 1) * limit) return 0;
        if (zero + one <= limit) { // (zero + one )的阶层 / (zero的阶层 * one的阶层)
            return getZuHe(zero, one, MOD);
        }
        return Class3129.numberOfStableArrays(zero, one, limit);
    }

    public static int getZuHe(int a, int b, int MOD) {
        int n = a + b;
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i % MOD;
        }
        long[] invFact = new long[n + 1];
        invFact[n] = modPow(fact[n], MOD - 2, MOD);
        for (int i = n; i >= 1; i--) {
            invFact[i - 1] = invFact[i] * i % MOD;
        }
        long res = fact[n] * invFact[a] % MOD;
        res = res * invFact[b] % MOD;
        return (int) res;
    }

    // 快速幂
    private static long modPow(long base, long exp, int mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return result;
    }

    /*
    public static int getZuHe(int a, int b, int MOD) {
        // 计算组合数 C(a+b, a) = (a+b)! / (a! * b!)
        int n = a + b;
        int k = Math.min(a, b);
        // 使用递推公式计算组合数
        long result = 1;
        for (int i = 1; i <= k; i++) {
            result = result * (n - i + 1);
            result /= i;
            result %= MOD;
            if (result > MOD) System.out.println(result);;
        }
        return (int)result;
    }
     */
}