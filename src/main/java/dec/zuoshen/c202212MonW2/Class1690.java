package dec.zuoshen.c202212MonW2;


public class Class1690 {

    public static void main(String[] args) {
        Class1690 obj = new Class1690();
        int[] stones = new int[]{5,3,1,4,2};
        System.out.println(obj.stoneGameVII(stones));
    }

    public int stoneGameVII(int[] stones) {
        int n = stones.length;
        int presum[] = new int[n + 1];
        for (int i = 0; i < n; i++) {
            presum[i + 1] = presum[i] + stones[i];
        }
        int [][]alice = new int[n][n];
        int [][]bob = new int[n][n];
        for (int L = n - 2; L >= 0; L--) {
            for (int R = L + 1; R < n; R++) {
                int sumLR = presum[R + 1] - presum[L];
                int a = sumLR - stones[L] + bob[L + 1][R];
                int b = alice[L + 1][R];
                int c = sumLR - stones[R] + bob[L][R - 1];
                int d = alice[L][R - 1];
                alice[L][R] = a - b > c - d ? a : c;
                bob[L][R] = a - b > c - d ? b : d ;
            }
        }
        return Math.abs(alice[0][n - 1] - bob[0][n - 1]);
    }

    public int f(int stones[], int L, int R, int sum) {
        if (L == R) return 0;
        int P1 = sum - stones[L] + g(stones, L + 1, R, sum - stones[L]);
        int against1 = f(stones, L + 1, R, sum - stones[L]);

        int P2 = sum - stones[R] + g(stones, L, R - 1, sum - stones[R]);
        int against2 = f(stones, L, R - 1, sum - stones[R]);
        return P1 - against1 > P2 - against2 ? P1 : P2;
    }

    public int g(int stones[], int L, int R, int sum) {
        if (L == R) return 0;
        int against1 = sum - stones[L] + g(stones, L + 1, R, sum - stones[L]);
        int P1 = f(stones, L + 1, R, sum - stones[L]);

        int against2 = sum - stones[R] + g(stones, L, R - 1, sum - stones[R]);
        int P2 = f(stones, L, R - 1, sum - stones[R]);
        return against1 - P1 > against2 - P2 ? P1 : P2;
    }
}
