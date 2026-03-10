package lc2025.lc202509.DPAndBinarySearch;

import java.util.Arrays;

public class Class300 {

    public static void main(String[] args) {
        int []nums = {1,3,6,7,9,4,10,5,6};
        //    min  = {{6,1},{5,3},{4,6},{3,7},{2,9},{[3,4],[2,4]},{[2,5],[1,10]},{2,5},{1,6}}
        //    min  = {{3,4},{3,4},{3,4},{3,3},{2,8},{1,9}};
        System.out.println(lengthOfLIS(nums));
    }

    public static int lengthOfLIS(int nums[]) {
        int N = nums.length;
        if (nums == null || N == 0) {
            return 0;
        }
        int tails[] = new int[N];
        int size = 0;
        for (int num : nums) {
            int next = Arrays.binarySearch(tails, 0, size, num);

            if (next < 0) {
                next = -next - 1;
            }

            tails[next] = num;

            if (next == size) {
                size++;
            }
        }
        return size;
    }

    public static int lengthOfLIS4(int[] nums) {
        int N = nums.length;
        int dp[] = new int[N];
        Arrays.fill(dp, 1);
        int max = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    public static int lengthOfLIS3(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // tails[i] 存储的是所有长度为 i+1 的递增子序列中，最小的那个结尾元素
        // 这个数组实际上是模拟了一个动态的递增序列
        int[] tails = new int[nums.length];
        int size = 0; // 当前 tails 数组的有效长度，也是当前找到的最长递增子序列的长度

        for (int num : nums) {
            // 使用二分查找 (Arrays.binarySearch) 找到 num 应该插入的位置
            // 注意: Arrays.binarySearch 如果没找到元素，会返回 (-(插入点) - 1)
            // 这里的目标是找到第一个大于或等于 num 的元素的索引 (lower_bound)
            int i = Arrays.binarySearch(tails, 0, size, num);

            // 如果 i < 0，表示 num 在 tails 中不存在
            // 那么 i 的实际值是 (-(插入点) - 1)
            // 真实的插入点 (idx) = -i - 1
            if (i < 0) {
                i = -i - 1;
            }

            // 将 num 放到找到的位置 i
            tails[i] = num;

            // 如果 i 等于当前的 size，说明 num 比 tails 中所有元素都大
            // 也就是它延长了最长递增子序列，所以 size 增加
            if (i == size) {
                size++;
            }
        }

        return size;
    }

    public static int lengthOfLIS2(int[] nums) {
        int N = nums.length;
        dp = new int[N];
        dp[N - 1] = process(nums, 0, Integer.MIN_VALUE);
        return dp[N - 1];
    }

    static int []dp;

    public static int process(int []nums, int i, int lastN) {
        if (i == nums.length) {
            return 0;
        }
        int no = process(nums, i + 1, lastN);
        int yes = 0;
        if (lastN < nums[i]) {
            yes = 1 + process(nums, i + 1, nums[i]);
        }
        dp[i] = Math.max(no, yes);
        return dp[i];
    }

    public static int binarySearch(int []arr, int target) {
        int l = 0, r = arr.length - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (arr[mid] <= target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

}
