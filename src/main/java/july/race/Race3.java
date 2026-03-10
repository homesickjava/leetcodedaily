package july.race;

public class Race3 {

    public static void main(String[] args) {
        System.out.println((int)Math.pow(10,9)+7);
    }

    public static int idealArrays2(int n, int maxValue) {
        int[] arr = new int[maxValue];
        for (int i = 0; i < maxValue; i++) {
            arr[i] = i+1;
        }
        for (int i = 0; i < arr.length; i++) {

        }
        return -1;
    }

    public static int idealArrays(int n, int maxValue) {
        long mod = (int)Math.pow(10,9)+7;
        int[][] dp = new int[maxValue][maxValue];
        for (int i = 0; i < maxValue; i++) {
            dp[i][i] = 1;
        }
        int max = 0;
        for (int i = maxValue; i >= 1; i--) {
            for (int j = i; j >= 1; j--) {
                if (i % j == 0) {
                    dp[i][j] = dp[i][j-1] + 1;
                }
            }
            max++;
        }
        return max;
    }


}
