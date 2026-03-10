package oct;

import java.util.Arrays;

public class Race10161 {

    public static void main(String[] args) {
        int []nums = new int[]{-10,8,6,7,-2,-3};
        System.out.println(findMaxK(nums));
    }

    public static int findMaxK(int[] nums) {
        Arrays.sort(nums);
        int L = 0, R = nums.length - L - 1;
        while (L < nums.length && R >= 0) {
            if (nums[L] + nums[R] == 0) {
                return Math.abs(nums[L]);
            } else if (nums[L] + nums[R] > 0) {
                R--;
            } else {
                L++;
            }
        }
        return -1;
    }

}
