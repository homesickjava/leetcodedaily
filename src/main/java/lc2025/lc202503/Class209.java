package lc2025.lc202503;

public class Class209 {

    public static void main(String[] args) {
        int target = 11, nums[] = new int[]{1,1,1,1,1,1,1,1};
        System.out.println(minSubArrayLen(target, nums));
    }

    public static int minSubArrayLen(int target, int[] nums) {
        int N = nums.length, left = 0, right = 0;
        int sum = 0;
        int minLen = Integer.MAX_VALUE;
        while (left <= right && right < N) {
            sum += nums[right];
            while (sum >= target) {
                minLen = Math.min(minLen, right - left + 1);
                sum -= nums[left];
                left++;
            }
            right++;
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}
