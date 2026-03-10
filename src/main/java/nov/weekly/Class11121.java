package nov.weekly;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Class11121 {

    public static void main(String[] args) {
        int nums[] = new int[]{15,77,97,26,53,41,26,13,12,18,17,42,13,33,34,70,48,65,62,78,33,60,96,53,23,14,60,70,57,41,29,12,79,65,52,30};
        System.out.println(distinctAverages(nums));
    }

    public static int distinctAverages(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int L = 0, R = n - 1;
        int sum = 0;
        Set<Integer> set = new HashSet<>();
        while (L < R) {
            sum = nums[L] + nums[R];
            set.add(sum);
            L++;
            R--;
        }
        return set.size();
    }

}
