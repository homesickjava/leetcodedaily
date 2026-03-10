package july.race;

public class Class232 {

    public long zeroFilledSubarray(int[] nums) {
        int l = Integer.MAX_VALUE;
        int r = Integer.MIN_VALUE;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                l = Math.min(l, i);
                r = Math.max(r, i);
                if (l <= r) {
                    int len = 2;
                    ans += (r - l + 1);
                    while (l <= r && len <= (r - l + 1)) {

                    }
                }
            } else {
                l = Integer.MAX_VALUE;
                r = Integer.MIN_VALUE;
            }
        }
        return ans;
    }


}
