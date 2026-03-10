package july.daily;

import java.util.HashMap;
import java.util.Map;

public class Class2341 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,3,2,1,3,2,2};
        int ans[] = numberOfPairs(nums);
    }

    public static int[] numberOfPairs(int[] nums) {
        if (nums == null)
            return null;
        if (nums.length == 1)
            return new int[]{0, 1};
        int n = nums.length;
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if (!map.containsKey(nums[i]))
                map.put(nums[i], 1);
            else {
                map.remove(nums[i]);
                ++count;
            }
        }
        return new int[]{count, map.size()};
    }



}
