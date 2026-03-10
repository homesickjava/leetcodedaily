package nov;

import java.util.Arrays;

public class Class215 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,2,3,1,2,4,5,5,6};
        System.out.println(findKthLargest(nums, 4));
    }

    public static int findKthLargest(int[] nums, int k) {
        int n = nums.length;
        Integer idx[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            idx[i] = i;
        }
        Arrays.sort(idx, (a, b) -> nums[b] - nums[a]);
        return nums[idx[k - 1]];
    }

}
