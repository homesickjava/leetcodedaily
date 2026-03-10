package jisuanzhihun;

/**
 * 给定一个正整数数组 nums 和一个整数 target 。
 *
 * 向数组中的每个整数前添加 '+' 或 '-' ，然后串联起所有整数，可以构造一个 表达式 ：
 *
 * 例如，nums = [2, 1] ，可以在 2 之前添加 '+' ，在 1 之前添加 '-' ，然后串联起来得到表达式 "+2-1" 。
 * 返回可以通过上述方法构造的、运算结果等于 target 的不同 表达式 的数目。
 */
public class ClassLCR102 {

    public static void main(String[] args) {

    }

    public int findTargetSumWays(int[] nums, int target) {
        long sum = 0l, mysum = 0;
        int N = nums.length;
        for (int i = 0; i < N; i++) {
            sum += nums[i];
        }
        if (sum == target) return 1;
        if (sum < target) return 0;
        long sub = sum - target;
        int ans = 0;
        for (int i = 0; i < N; i++) {
            if (nums[i] > sub) continue;
            if (nums[i] == sub) ans++;
            else {
                if (mysum == sub) {
                    ans++;
                    mysum = 0l;
                } else if (mysum > sub) {

                } else {

                }
            }
        }
        return ans;
    }
}
