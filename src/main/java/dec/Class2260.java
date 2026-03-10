package dec;


public class Class2260 {

    public static void main(String[] args) {
        Class2260 obj = new Class2260();
        int[] cards = new int[]{70,37,70,41,1,62,71,49,38,50,29,76,29,41,22,66,88,18,85,53};
        System.out.println(obj.minimumCardPickup(cards));
    }

    public int minimumCardPickup(int[] cards) {
        int n = cards.length;
        int dp[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (cards[i] == cards[j]) dp[i][j] = j - i + 1;
            }
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i + 1][j], dp[i][j - 1]);
            }
        }
        int ans = dp[0][n - 1];
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    public int getMinPick(int[] cards, int i, int j) {
        if (i == j) return Integer.MAX_VALUE;
        if (cards[i] == cards[j]) return j - i + 1;
        return Math.min(getMinPick(cards, i + 1, j), getMinPick(cards, i, j - 1));
    }

}
