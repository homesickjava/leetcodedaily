package sep;

import java.util.HashMap;
import java.util.Map;

public class Class810 {

    public static void main(String[] args) {
        int []nums = new int[]{0,0,0,1};
        System.out.println(xorGame(nums));
    }

    public static boolean xorGame(int[] nums) {
        if (nums.length == 1) {
            return false;
        } else if (nums.length == 2) {
            if (nums[0] == 0 && nums[1] == 0) {
                return false;
            }
            return true;
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int k : nums) {
            if (!map.containsKey(k)) {
                map.put(k, 1);
            } else {
                map.put(k, map.get(k) + 1);
            }
        }
        int xor = -1;
        int dualCount = 0;
        int singleCount = 0;
        for (int key : map.keySet()) {
            if (map.get(key) % 2 == 0) {
                dualCount += map.get(key) / 2;
            } else {
                singleCount += map.get(key);
                if (xor == -1) {
                    xor = key;
                } else {
                    xor = xor ^ key;
                }
            }
        }
        if (xor == 0) {
            return true;
        }
        return singleCount % 2 == 0;
    }
}
