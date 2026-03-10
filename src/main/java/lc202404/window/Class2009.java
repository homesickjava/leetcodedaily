package lc202404.window;

import java.util.*;

public class Class2009 {

    public static void main(String[] args) {
        int[] nums = new int[]{11,44,25,49,40,41,6,9,49,4,47,12,32,49,26,30,2,23,17};
        System.out.println(minOperations(nums));
    }

    public static int minOperations(int[] nums) {
        Arrays.sort(nums);
        int N = nums.length;
        int ans = Integer.MAX_VALUE;
        int cnt = 0, dup = 0;
        int l = 0, r = l;
        while (l <= r && r < N) {
            if (l >= 1 && nums[l] == nums[l - 1]) {
                dup--;
            }
            int left = nums[l];
            int right = left + N - 1;
            while (r < N && nums[r] >= left && nums[r] <= right) {
                cnt++;
                if (r >= 1 && nums[r] == nums[r - 1]) {
                    dup++;
                }
                r++;
            }
            ans = Math.min(ans, N - cnt + dup);
            l++;
            cnt--;
        }
        return ans;
    }


}
