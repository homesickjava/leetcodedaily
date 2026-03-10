package oct;

public class Class1800 {

    public static void main(String[] args) {
        int nums[] = new int[]{6};
        System.out.println(maxAscendingSum(nums));
    }

    public static int maxAscendingSum(int[] nums) {
        int sum = 0;
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            if (sum == 0) {
                sum = nums[i];
            }
            if (i + 1 < nums.length && nums[i] < nums[i + 1]) {
                sum += nums[i+1];
            } else {
                max = Math.max(sum, max);
                sum = 0;
            }
        }
        max = Math.max(sum, max);
        return max;
    }

}
