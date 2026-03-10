package lc2025.lc202510;

import java.util.ArrayList;
import java.util.List;

public class Class3350 {

    public static void main(String[] args) {
        List<Integer> nums = List.of(5,8,-2,-1);
        System.out.println(maxIncreasingSubarrays(nums));
    }

    public static int maxIncreasingSubarrays(List<Integer> nums) {
        int n = nums.size();
        if (n == 0) return 0;
        if (n < 2) return 1;
        int cnt = 1, present = 0, ans = 0;
        for (int i = 1; i < n; ++i) {
            if (nums.get(i - 1) < nums.get(i)) {
                ++cnt;
            } else {
                present = cnt;
                cnt = 1;
            }
            ans = Math.max(ans, Math.min(present, cnt));
            ans = Math.max(ans, cnt / 2);
        }
        return ans;
    }

}
