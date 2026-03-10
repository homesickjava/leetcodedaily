package nov.weekly;



public class ClimbingDP {

    public static void main(String[] args) {
        System.out.println(fib(4 ));
//        System.out.println(climbStairs(1));
//        int cost[] = new int[]{1,100,1,1,1,100,1,1,100,1};
//        System.out.println(minCostClimbingStairs(cost));
//        System.out.println(countGoodStrings(3,3,1,1));
    }

    /**
     * 和本题类似的题目，70. 爬楼梯
     */
    public static int climbStairs(int n) {
        int []dp = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            if (i <= 1)
                dp[i] = 1;
            else if (i == 2)
                dp[i] = 2;
            else
                dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }

    /**
     * 和本题类似的题目，746. 使用最小花费爬楼梯
     */
    public static int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int dp[] = new int[n + 1];
        dp[0] = 0;
        dp[1] = Math.min(dp[0], cost[1]);
        for (int i = 2; i < n + 1; i++) {
            dp[i] = Math.min(dp[i - 1] + cost[i - 1],
                        dp[i - 2] + cost[i - 2]);
        }
        return dp[n];
    }

    //509. 斐波那契数
    public static int fib(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static int countGoodStrings(int low, int high, int zero, int one) {
        int [][][]dp = new int[2][zero + 100][one + 100];
        dp[0][0][0] = 0;
        int []arr = new int[]{low, high}; //在Low长度下，或者是在high长度下
        int count0 = 0, count1 = 0;
        int max0 = 0, max1 = 0;
        for (int i = 0; i < arr.length; i++) {
            count0 = arr[i] / zero;
            count1 = arr[i] / one;
            int k = 0;
            while (k <= count0) {
                int res = (arr[i] - k * zero) / one;
                if (k * zero + res * one == arr[i]) {
                    //k == count : 全是0,  k == 0 : 全是1
                    if (k == count0 || k == 0) {
                        dp[i][k][res] = 1;
                    } else {
                        dp[i][k][res] = dp[i][k - 1][res] + dp[i][k][res - 1];
                    }
                    max0 = Math.max(max0, k);
                    max1 = Math.max(max1, res);
                }
                k++;
            }
            k = 0;
            while (k <= count1) {
                int res = (arr[i] - k * one) / zero;
                if (k * one + res * zero == arr[i]) {
                    if (k == 0 || k == count1) {
                        dp[i][res][k] = 1;
                    } else {
                        dp[i][res][k] = dp[i][res - 1][k] + dp[i][res][k - 1];
                    }
                    max0 = Math.max(max0, res);
                    max1 = Math.max(max1, k);
                }
            }
        }
        return dp[low][max0][max1];
    }

    public static int countGoodStrings3(int low, int high, int zero, int one) {
        //for low
        int ans = 0;
        int l = 0, h = 0; //求在low长度内的最大和最小值
        int count0 = 0, count1 = 0;
        int []arr = new int[]{low, high};
        for (int m = 0; m < arr.length; m++) {
            low = arr[m];
            int len = low;
            if (len % zero != 0) {
                while (len % zero != 0 && len > one * count0) {
                    len = len - one * count0;
                    count0++;
                }
                count0--;
                l = Integer.parseInt("0".repeat((low - count0 * one) / zero) + "1".repeat(count0), 2);
            }
            len = low;
            if (len % one != 0) {
                while (len % one != 0 && len > zero * count1) {
                    len = len - zero * count1;
                    count1++;
                }
                count1--;
                h = Integer.parseInt("1".repeat((low - count1 * zero) / one) + "0".repeat(count1), 2);
            } else {
                h = Integer.parseInt("1".repeat(low), 2);
            }
            for (int i = l; i <= h; i++) {
                String s = Integer.toBinaryString(i);
                if (s.indexOf("0".repeat(zero)) >= 0 && s.indexOf("1".repeat(one)) >= 0) {
                    ans++;
                }
            }
        }
        return ans;
    }

    public int countGoodStrings2(int low, int high, int zero, int one) {
        int mod = 1000000007;
        StringBuilder sb = new StringBuilder();
        int ans = 0;
        /**
         * 1, 只有0
         * 2， 只有1
         * 3，两种混合
         */
        int count0 = low % zero == 0 ? low / zero : -1;
        int count1 = low % one == 0 ? low / one : -1;
        if (count0 != -1 && count1 != -1) {
            String s1 = "1".repeat(count1);
            int num = Integer.parseInt(s1, 10);
            for (int i = 0; i <= num; i++) {
                String binary = Integer.toBinaryString(i);
                if (binary.indexOf("1".repeat(one)) >= 0) {
                    ans++;
                    ans = ans % mod;
                }
            }
        } else if (count0 == -1) {
            int k = 1;
            while (count0 == -1 && one*k < low) {
                count0 = (low - one*k) % zero;
                k++;
            }

        }
        return ans;
    }

}
