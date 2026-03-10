package dec.daily;

public class Class1827 {

    public static void main(String[] args) {
        int[] nums = new int[]{8};
        System.out.println(minOperations(nums));
    }

    public static int minOperations(int[] nums) {
        int ans = 0;
        int k = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] <= k) {
                k = k + 1;
                ans += k - nums[i];
            } else {
                k = nums[i];
            }
        }
        return ans;
    }


}
