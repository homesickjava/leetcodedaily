package sep;

import java.util.HashMap;
import java.util.Map;

public class Race9252 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,2,3,3,2,2};
        System.out.println(longestSubarray(nums));
    }

    public static int longestSubarray(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        int L = -1;
        int R = -1;
        int len = 1;
        for (int i = 0; i < nums.length; i++) {
            boolean con = condition(nums, i, max);
            if (con) {
                L = i;
                while (i < nums.length - 1 && condition(nums, ++i, max)) {
                    len = Math.max(len, i - L + 1);
                }
            }
        }
        return len;
    }

    public static boolean condition(int[] nums, int i, int max) {
        if (nums[i] == max) {
            return true;
        }
        return false;
    }

}
