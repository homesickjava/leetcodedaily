package august.race;

public class Race64 {

    public static void main(String[] args) {
        int nums[] = new int[]{12,9,7,6,17,19,21};
        System.out.println(minimumReplacement2(nums));
    }

    public static long minimumReplacement2(int[] nums) {
        long count = 0;
        for (int i = nums.length - 2, j = nums[nums.length - 1]; i >= 0; i--) {
            count += (nums[i] - 1) / j;
            j = nums[i] / ((nums[i] + j - 1) / j);
        }
        return count;
    }

    public static long minimumReplacement(int[] nums) {
        long ans = 0l;
        int n = nums.length;
        int old = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] > old) {
                if (nums[i] % old != 0) {
                    int multiple = nums[i] / old;
                    ans += multiple;
                    old = Math.min(old, nums[i] / (multiple + 1));
                } else {
                    ans += nums[i] / old - 1;
                }
            } else {
                old = nums[i];
            }
        }
        return ans;
    }




}
