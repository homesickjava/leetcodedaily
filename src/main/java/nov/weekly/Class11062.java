package nov.weekly;

import java.util.*;

public class Class11062 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,2,3,4,5,6,7,8};
        System.out.println(maximumSubarraySum(nums, 8));
    }

    public static long maximumSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long sum = 0;
        long ans = 0;
        TreeMap<Integer, Integer> hash = new TreeMap<>();
        for (int i = 0; i < k - 1; i++) {
            sum += nums[i];
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = k - 1; i < n; i++) {
            sum += nums[i];
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);

            if (hash.size() == k) {
                ans = Math.max(ans, sum);
            }

            int prev = i - k + 1;
            hash.put(nums[prev], hash.getOrDefault(nums[prev], 0) - 1);

            if (hash.get(nums[prev]) == 0) {
                hash.remove(nums[prev]);
            }

            sum -= nums[prev];
        }
        return ans;
    }

    public static long maximumSubarraySum4(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;
        int sum = 0;
        TreeMap<Integer, Integer> hash = new TreeMap<>();
        for (int i = 0; i < k - 1; i++) {
            sum += nums[i];
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);
        }

        for (int i = k - 1; i < n; i++) {
            sum += nums[i];
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);
            if (hash.size() == k) {
                ans = Math.max(ans, sum);
            }

            int prev = i - k + 1;
            hash.put(nums[prev], hash.getOrDefault(nums[prev], 0) - 1);

            if (hash.get(nums[prev]) == 0) {
                hash.remove(nums[prev]);
            }

            sum -= nums[prev];

        }

        return ans;
    }

    public static long maximumSubarraySum3(int[] nums, int k) {
        int n = nums.length;
        Integer arr[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i;
        }
        Long sum[] = new Long[n - k];
        long s = 0;
        for (int i = 0; i < k; i++) {
            s += nums[i];
        }
        sum[0] = s;
        int L = 0, R = k;
        for (int i = 1; i < n; i++) {
            if (sum[i-1] != 0 && nums[i] > nums[L] && !hasSameEle(nums, L, R)) {
                sum[i] = sum[i - 1] + nums[R] - nums[L];
            } else {
                sum[i] = 0L;
            }
        }
        Arrays.sort(sum, Collections.reverseOrder());
        return sum[0];
    }

    public static long maximumSubarraySum2(int[] nums, int k) {
        long sum = nums[0];
        long max = nums[0];
        int L = 0, R = L + k;
        while (L < R && R < nums.length){
            if (R < nums.length && nums[R] > (L >= 1 ? nums[L - 1] : 0)) {
                if (hasSameEle(nums, L, R)) {
                    L++;R++;
                } else {
                    while (L < R && L < nums.length) {
                        sum += nums[L++];
                    }
                    max = Math.max(max, sum);
                    sum = 0;
                }
            }
        }
        return max;
    }

    public static boolean hasSameEle(int[] nums, int L, int R) {
        Set<Integer> set = new HashSet<>();
        for (int i = L; i < R; i++) {
            set.add(nums[i]);
        }
        return set.size() < R - L;
    }

}
