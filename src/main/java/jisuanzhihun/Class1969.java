package jisuanzhihun;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Class1969 {

    public static void main(String[] args) {
        System.out.println(minNonZeroProduct(5));
    }

    static int MOD = (int) (1e9 + 7);
    public static int minNonZeroProduct(int p) {
        // 0001 0010 0011 0100 0101 0110 0111 1000 1001 1010 1011 1100 1101 1110 1111
        // 0001 0001 0001 0001 0001 0001 0001 1110 1110 1110 1110 1110 1110 1110
        long k = (1l << p) - 1;
        return (int) ((k % MOD) * (int) pow(k - 1, p - 1) % MOD) % MOD;
    }

    private static long pow(long num, long n) {
        num %= MOD;
        long res = 1;
        while (n-- > 0) {
            res = res * num % MOD;
            num = num * num % MOD;
        }
        return res;
    }

}
