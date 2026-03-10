package jisuanzhihun;

public class Class1997 {

    public static void main(String[] args) {
        int[] nextVisit = {0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        System.out.println(firstDayBeenInAllRooms(nextVisit));
    }

    static int N = 0;
    static int MOD = 1000000007;
    public static int firstDayBeenInAllRooms(int[] nextVisit) {
        N = nextVisit.length;
        int[] dp = new int[N];
        dp[0] = 1;
        return findDP(nextVisit, 0, 0, 1, dp);
    }

    public static int findDP(int[] nextVisit, int i, int day, int time, int[] dp) {
        if (i == N - 1) {
            dp[N - 1] = day;
            return dp[N - 1];
        }
        if (dp[i] % 2 == 0) {
            dp[(i + 1) % N]++;
            findDP(nextVisit, (i + 1) % N, (day + 1) % MOD, (time + 1) % MOD, dp);
        } else {
            dp[nextVisit[i]]++;
            findDP(nextVisit, nextVisit[i], (day + 1) % MOD, (time + 1) % MOD, dp);
        }
        return dp[N - 1];
    }

}
