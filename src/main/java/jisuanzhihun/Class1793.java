package jisuanzhihun;

import java.util.Arrays;

public class Class1793 {

    public static void main(String[] args) {
        int []nums = {5,5,4,5,4,1,1,1};
        int k = 0;
        System.out.println(maximumScore(nums, k));
    }

    public static int maximumScore(int[] nums, int k) {
        int N = nums.length, score = 0;
        Integer id[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        Arrays.sort(id, (a, b) -> nums[a] - nums[b]);
        int mindp[][] = new int[N][N];
        for (int i = 0; i <= k; i++) {
            mindp[id[i]][k] = nums[id[i]];
        }
        for (int j = k; j < N; j++) {
            mindp[k][id[j]] = nums[id[j]];
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <= k; i++) {
            min = Math.min(min, mindp[i][k]);
            for (int j = k; j < N; j++) {
                min = Math.min(min, mindp[k][j]);
            }
        }
        return score;
    }


}
