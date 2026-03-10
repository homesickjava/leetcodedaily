package august.race;

public class Race931 {

    public static void main(String[] args) {
        int []nums = new int[]{0,0,0};
        System.out.println(findSubarrays(nums));
    }

    public static boolean findSubarrays(int[] nums) {
        if (nums == null || nums.length <= 2) {
            return false;
        }
        if (isAsend(nums)) {
            return false;
        }
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            sum1 = nums[i] + nums[i + 1];
            for (int j = i + 1; j < nums.length - 1; j++) {
                sum2 = nums[j] + nums[j + 1];
                if (sum1 == sum2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isAsend(int[] nums) {
        int i = 0;
        while (i < nums.length - 1) {
            if (nums[i] >= nums[i + 1]) {
                return false;
            }
            i++;
        }
        return true;
    }

}
