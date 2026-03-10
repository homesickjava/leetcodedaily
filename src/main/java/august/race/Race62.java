package august.race;

import java.util.HashMap;

public class Race62 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,2,3,4,5};
        System.out.println(countBadPairs2(nums));
    }


    public static long countBadPairs2(int[] nums) {
        long result = nums.length * (nums.length - 1L) / 2;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            result -= map.getOrDefault(nums[i] - i, 0);
            map.put(nums[i] - i, map.getOrDefault(nums[i] - i, 0) + 1);
        }
        return result;
    }

    public static long countBadPairs(int[] nums) {
        long ans = 0l;
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (j - i != nums[j] - nums[i]) {
                    ans++;
                }
            }
        }
        return ans;
    }




}
