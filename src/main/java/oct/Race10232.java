package oct;

public class Race10232 {

    public int subarrayGCD(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;
        int l = 0, r = 0;
        for (int i = 0; i < n; i++) {
            while (l <= r && r <= n) {

            }
        }
        return ans;
    }

    public int getGCD(int nums[], int l, int r, int ans, int k) {
        if (l == r) {
            return nums[l] == k ? 1 : 0;
        }
        int bigger = nums[l] >= nums[r] ? nums[l] : nums[r];
        int smaller = bigger == nums[l] ? nums[r] : nums[l];
        int max = Math.max(getGCD(nums, l, r, ans, k), bigger/smaller);
        ans += max == k ? 1 : 0;
        return ans;
    }

}
