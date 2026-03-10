package oct;

import java.util.HashSet;
import java.util.Set;

public class Race10162 {

    public static void main(String[] args) {
        int nums[] = new int[]{2,2,2};
        System.out.println(countDistinctIntegers(nums));
    }

    public static int countDistinctIntegers(int[] nums) {
        int ans = nums.length;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < ans; i++) {
            set.add(nums[i]);
            StringBuilder sb = new StringBuilder().append(nums[i]).reverse();
            int i1 = Integer.parseInt(sb.toString());
            set.add(i1);
        }
        return set.size();
    }

}
