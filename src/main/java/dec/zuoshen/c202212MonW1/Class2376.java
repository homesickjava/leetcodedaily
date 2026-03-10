package dec.zuoshen.c202212MonW1;

public class Class2376 {

    public static void main(String[] args) {
        System.out.println(countSpecialNumbers(20));
    }

    public static int countSpecialNumbers(int n) {
        int ans = 0;
        int N = String.valueOf(n).length();
        for (int i = 1; i < N; i++) {
            ans += all(i);
        }
        int firstNumber = N / offset[N];
        ans += (firstNumber - 1) * small(N - 1, 9);
        ans += process(n, N, N - 1, 1 << firstNumber);
        return ans;
    }

    public static int all(int bits) {
        int ans = 9;
        int cur = 9;
        while (--bits != 0) {
            ans *= cur--;
        }
        return ans;
    }

    public static int small(int bits, int candidate) {
        int ans = 1;
        for (int i = 0; i < bits; i++, candidate--) {
            ans *= candidate;
        }
        return ans;
    }

    public static int[] offset = {
        0,
        1,
        10,
        100,
        1000,
        10000,
        100000,
        1000000,
        10000000,
        100000000,
        1000000000
    };

    public static int process(int num, int len, int rest, int status) {
        if (rest == 0) return 1;
        int cur = (num / offset[rest]) % 10;
        int cnt = 0;
        for (int i = 0; i < cur; i++) {
            if ((status & (1 << i)) == 0) {
                cnt++;
            }
        }
        int ans = cnt * small(rest - 1, 9 - (len - rest));
        if ((status & (1 << cur)) == 0) {
            ans += process(num, len, rest - 1, status | (1 << cur));
        }
        return ans;
    }

    //数位DP
    public static int countSpecialNumbers2(int n) {
        String s = String.valueOf(n);
        int N = s.length();
        int ans = 0;
        for (int i = 0; i < N; i++) {
            int k = Integer.parseInt(String.valueOf(s.charAt(i)));
            int bit = i == 0 ? 1 : 0;
            int q = 1;
            while (bit < k) {
                for (int j = i + 1; j < N; j++) {
                    q *= (10 - j);
                }
                if (bit == 0) ans += q;
                else {
                    ans += bit * q;
                }
                bit++;
            }
        }
        return ans;
    }


}
