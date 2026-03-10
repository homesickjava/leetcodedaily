package nov;


public class Class32 {

    public static void main(String[] args) {
        System.out.println((int)')' - 41);
//        System.out.println(longestValidParentheses("((())"));
    }

    public static int longestValidParentheses(String s) {
        if (s == null || s.length() <= 1)
            return 0;
        char[] arr = s.toCharArray();
        int n = s.length();

        int dp[][][] = new int[n][n][2];
        dp[0][0][41 - (int)arr[0]]++;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {

            }
        }
        return dp[n - 1][n - 1][1];
    }

    public static int process(char[] arr, int index, int count) {
        if (index == arr.length) {
            return 0 - Math.abs(count);
        }
        if (count < 0) {
            return process(arr, index, 0);
        } else {
            if (arr[index] == '(') count++;
            else count--;
            int ans = 1 + process(arr, index + 1, count);
            return ans;
        }
    }

}
