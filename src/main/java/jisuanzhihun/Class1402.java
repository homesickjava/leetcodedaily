package jisuanzhihun;

import java.util.Arrays;

public class Class1402 {

    public static void main(String[] args) {
        int []satisfaction = new int[]{-5,-7,8,-2,1,3,9,5,-10,4,-5,-2,-1,-6};
        System.out.println(maxSatisfaction2(satisfaction));
    }

    public static int maxSatisfaction2(int[] satisfaction) {
        Arrays.sort(satisfaction);
        int max = 0, sum = 0, ans = 0;
        int N = satisfaction.length;
        for (int i = N - 1; i >= 0; i--) {
            sum += satisfaction[i];
            max += sum;
            ans = Math.max(ans, max);
        }
        return ans;
    }

    public static int maxSatisfaction(int[] satisfaction) {
        Arrays.sort(satisfaction);
        int max = 0;
        int N = satisfaction.length;
        for (int i = 0; i < N; i++) {
            max += satisfaction[i] * (i + 1);
        }
        if (satisfaction[0] >= 0) {
            return max;
        } else {
            int sum = 0, neg = 0;
            for (int i = 0; i < N; i++) {
                if (satisfaction[i] >= 0) {
                    sum += satisfaction[i];
                } else {
                    neg += satisfaction[i];
                }
            }
            int pos = 0, idx = -1;
            for (int i = 0; i < N; i++) {
                if (neg + sum > 0) {
                    idx = idx == -1 ? i : idx;
                    pos += satisfaction[i] * (i - idx + 1);
                } else {
                    neg -= satisfaction[i];
                }
            }
            return pos;
        }
    }

}
