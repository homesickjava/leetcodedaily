package august.daily;

import java.util.Arrays;

public class Class1464 {

    public static void main(String[] args) {
        int []nums = new int[]{3,4,5,2};
        System.out.println(maxProduct(nums));
    }

    public static int maxProduct(int[] nums) {
        Arrays.sort(nums);
        return (nums[nums.length - 1] - 1) * (nums[nums.length - 2] - 1);
    }

    public static int maxProduct2(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j) {
                    ans = Math.max(ans, (nums[i] - 1) * (nums[j] - 1));
                }
            }
        }
        return ans;
    }

}
