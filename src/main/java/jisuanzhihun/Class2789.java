package jisuanzhihun;

public class Class2789 {

    public static void main(String[] args) {
        int[] nums = new int[]{5,3,3};
        System.out.println(maxArrayValue(nums));
    }

    public static long maxArrayValue(int[] nums) {
        int N = nums.length;
        int i = N - 2;
        long max = nums[i + 1];
        while (i >= 0) {
            max = max >= nums[i] ? max + nums[i] : nums[i];
            i--;
        }
        return max;
    }

}
