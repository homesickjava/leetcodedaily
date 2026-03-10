package july.daily;

import java.util.HashMap;
import java.util.Map;

public class Class2342 {

    public static void main(String[] args) {
        int nums[] = new int[]{229,398,269,317,420,464,491,218,439,153,482,169,411,93,147,50,347,210,251,366,401};
        int res = maximumSum(nums);
        System.out.println(res);
    }

    public static int maximumSum(int[] nums) {
        int n = nums.length;
        int[] sums = new int[n];
        String[] str = new String[n];
        for (int i = 0; i < n; i++) {
            str[i] = String.valueOf(nums[i]);
        }
        for (int i = 0; i < n; i++) {
            char[] arr = str[i].toCharArray();
            for (int j = 0; j < arr.length; j++) {
                sums[i] += Integer.parseInt(String.valueOf(arr[j]));
            }
        }
        int ans = -1;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (!map.containsKey(sums[i]))
                map.put(sums[i], nums[i]);
            else {
                ans = Math.max(ans, map.get(sums[i]) + nums[i]);
                int bigger = Math.max(nums[i], map.get(sums[i]));
                map.put(sums[i], bigger);
            }
        }
        return ans;
    }


}
