package oct;

import java.util.stream.IntStream;

public class Race10301 {

    public static void main(String[] args) {
        int []nums = new int[]{1,3,6,10,12,15};
        System.out.println(averageValue(nums));
    }

    public static int averageValue(int[] nums) {
        return (int)IntStream.of(nums).filter(t -> t % 6 == 0).average().orElseGet(() -> 0);
    }

    public static int averageValue2(int[] nums) {
        int sum = 0;
        int count = 0;
        if (count == 0) {
            return 0;
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 6 == 0) {
                sum += nums[i];
                count++;
            }
        }
        return sum / count;
    }

}
