package nov.weekly;


import java.util.HashMap;
import java.util.Map;

public class W11274 {

    public static void main(String[] args) {
        int nums[] = new int[]{7,1,3,4,2,5,6};
        System.out.println(countSubarrays(nums, 4));
    }

    public static int countSubarrays(int[] nums, int k) {
        int ans = 0;
        int n = nums.length;
        int idxK = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == k) {
                idxK = i;
                break;
            }
        }
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for (int i = idxK; i < n; i++) {
            sum += nums[i] == k ? 0 : nums[i] > k ? 1 : -1;
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        sum = 0;
        for (int i = idxK; i >= 0; i--) {
            sum += nums[i] == k ? 0 : nums[i] > k ? 1 : -1;
            ans += map.getOrDefault(0 - sum, 0);
            ans += map.getOrDefault(1 - sum, 0);
        }
        return ans;
    }

}
