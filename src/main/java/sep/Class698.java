package sep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Class698 {

    public static void main(String[] args) {
        int nums[] = new int[]{4, 3, 2, 3, 5, 2, 1};
        Arrays.sort(nums);
        System.out.println(Arrays.binarySearch(nums, 4));
    }

    public static boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        boolean f = false;
        int ans = 0;
        for (int n : nums) {
            sum += n;
        }
        f = sum % k == 0;
        if (!f) {
            return false;
        } else {
            int avg = sum / k;
            Arrays.sort(nums);
            int n = nums.length;
            if (nums[n] > avg) {
                return false;
            }
            List<Integer> list = new ArrayList<>();
            for (int num : nums)
                list.add(num);
            int L = 0;
            int R = n - 1;
            while (L < R) {
                if (nums[R] == avg) {
                    ans++;
                    R--;
                    list.remove(list.size() - 1);
                }
            }
            while (L < R){
                int sum1 = nums[L] + nums[R];
                if (sum1 < avg) {
                    if (list.contains(avg - sum1)) {
                        ans++;
                        list.remove(avg - sum1);
                    }
                } else if (sum1 == avg) {
                    ans++;
                    L++;
                    R--;
                    list.remove(0);
                    list.remove(list.size() - 1);
                } else {
                    return false;
                }
            }
        }
        return false;
    }


}
