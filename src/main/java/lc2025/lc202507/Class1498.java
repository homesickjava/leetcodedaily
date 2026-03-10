package lc2025.lc202507;

public class Class1498 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,5,6,7};
        int target = 9;
        System.out.println(numSubseq(nums, target));
    }

    public static int numSubseq(int[] nums, int target) {
        long res = 0l;
        int MOD = 1000000007;
        int N = nums.length;
        int l = 0, r = 0;
        while (l <= r && r < N) {
            if (nums[l] + nums[r] <= target) {
                res += r - l + 1;
                r++;
            }
        }
        return (int) res;
    }
}
