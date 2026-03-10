package nov.weekly;


import java.util.Arrays;

public class Class805 {

    public static void main(String[] args) {
        int []nums = new int[]{1,2,3,4,5,6,7,8};
        System.out.println(splitArraySameAverage(nums));
    }

    public static boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return false;
        int sum = Arrays.stream(nums).sum();
        for (int i = 0; i < n; i++)
            nums[i] = nums[i] * n - sum;
        int dp[][] = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

            }
        }
        return false;
    }

    public void process(int [][]dp, int i) {

    }


}
