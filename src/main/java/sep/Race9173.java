package sep;

import java.util.Arrays;

public class Race9173 {

    public static void main(String[] args) {
        int[] nums = new int[]{8,10,8};
        int ans[] = smallestSubarrays(nums);
        for (int k : ans) {
            System.out.println(k);
        }
    }

    public static int[] smallestSubarrays(int[] nums) {
        int n = nums.length;
        int[] max = new int[n];
        int ans[] = new int[n];
        boolean flag[] = new boolean[n];
        Arrays.fill(ans, 1);
        for (int i = 0; i < n; i++) {
            int xor = nums[i];
            int k = i;
            while (k < n) {
                max[i] = Math.max(max[i], xor);
                if (k < n - 1) {
                    xor |= nums[k + 1];
                }
                k++;
            }
        }

        for (int i = 0; i < n; i++) {
            int xor = nums[i];
            if (xor == max[i]) {
                flag[i] = true;
                continue;
            }
            int k = i;
            while (k < n) {
                if (k < n - 1) {
                    xor |= nums[k + 1];
                }
                k++;
                if (xor < max[i]) {
                    ans[i]++;
                } else {
                    break;
                }
            }
            if (i != n - 1 && !flag[i])
                ans[i] += 1;
        }
        return ans;
    }


}
