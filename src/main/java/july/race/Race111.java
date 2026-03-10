package july.race;

import java.util.Arrays;

public class Race111 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,5,0,3,5};
        System.out.println(minimumOperations(nums));
    }


    public static int minimumOperations(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1 && nums[0] == 0) {
            return 0;
        }
        int ans = 0;
        Arrays.sort(nums);
        int old = 0;
        for (int i = 0; i < nums.length; i++) {
            if (old != nums[i]) {
                ans++;
            }
            old = nums[i];
        }
        return ans;
    }


}
