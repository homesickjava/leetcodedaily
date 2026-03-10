package july.race;

import java.util.HashSet;
import java.util.Set;

public class Race244 {
    public static void main(String[] args) {
        int []nums = new int[]{1,2,3,1};
        System.out.println(countExcellentPairs(nums,3));
    }

    public static long countExcellentPairs(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int arr1[] = new int[32];
        int ans = 0;
        Set<Integer> set2 = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < 32; j++) {
                if (((nums[i]>>j) & 1 ) == 1 ) {
                    arr1[i] += 1;
                }
            }
            if (arr1[i] >= k) {
                ans++;
                set2.add(nums[i]);
            }
        }
        ans += set.size() * set2.size();
        return set.size();
    }

}