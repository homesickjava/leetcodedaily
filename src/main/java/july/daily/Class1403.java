package july.daily;

import java.util.*;

public class Class1403 {

    public static void main(String[] args) {
        Class1403 obj = new Class1403();
        int nums[] = new int[]{7,4,2,8,1,7,7,10};
        System.out.println(obj.minSubsequence(nums));
    }


    public List<Integer> minSubsequence(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int sum = 0;
        int sums[] = new int[n];
        int orderarr[] = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            orderarr[(n-1) - i] = nums[i];
        }
        for (int i = 0; i < n; i++) {
            sum += orderarr[i];
            sums[i] = sum;
        }
        List<Integer> list = new ArrayList<>();
        List<Integer> ans = process(orderarr, sums, 0, 0, list);
        Collections.sort(ans, Collections.reverseOrder());
        return ans;
    }

    public List<Integer> process(int[] nums, int sums[], int L, int R, List<Integer> list) {
        if (L <= R && R < sums.length) {
            int sum = L == 0 ? sums[R] : sums[R] - sums[L - 1];
            int rest = sums[sums.length - 1] - sum;
            if (sum > rest) {
                for (int i = L; i <= R; i++) {
                    list.add(nums[i]);
                }
                return list;
            } else {
                return process(nums, sums, L, ++R, list);
            }
        } else {
            return list;
        }
    }
}
