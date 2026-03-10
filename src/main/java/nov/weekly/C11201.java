package nov.weekly;

import java.util.Arrays;

public class C11201 {

    public static void main(String[] args) {
        int []nums = new int[]{1,3,1,2,4};
        System.out.println(unequalTriplets(nums));
    }


    public static int unequalTriplets(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int max = nums[n - 1];
        int arr[] = new int[max + 1];
        for (int i = 0; i < n; i++) {
            arr[nums[i]]++;
        }
        int ans = 1;
        int res = 0;
        int count = 0;
        for (int i = 0; i <= max; i++) {
            for (int j = i; j <= max; j++) {
                if (arr[j] != 0) {
                    ans *= arr[j];
                    count++;
                    if (count == 3) {
                        res += ans;
                        ans = 1;
                        count = 0;
                    }
                }
            }
        }
        return res;
    }
}
