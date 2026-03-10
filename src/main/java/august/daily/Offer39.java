package august.daily;


import java.util.HashMap;
import java.util.Map;

public class Offer39 {

    public static void main(String[] args) {
        int nums[] = new int[]{3, 2, 3};
        System.out.println(majorityElement(nums));
    }

    public static int majorityElement(int[] nums) {
        if (nums.length == 1)
            return nums[0];
        Map<Integer, Integer> map = new HashMap<>();
        int max = 0;
        int ans = 0;
        for (int k : nums) {
            if (!map.containsKey(k))
                map.put(k,1);
            else {
                if (max == map.get(k))
                    ans = k;
                map.put(k, map.get(k) + 1);
            }
            max = Math.max(max, map.get(k));
        }
        return ans;
    }

}
