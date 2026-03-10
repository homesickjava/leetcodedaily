package lingshentidan.dp.simple2;


import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Class740 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,1,1,2,4,5,5,5,6};
        System.out.println(deleteAndEarn(nums));
    }

    public static int deleteAndEarn(int[] nums) {
        Arrays.sort(nums);
        int N = nums.length;
        int max = nums[N - 1];
        int []dp = new int[max + 1];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for (int i = 1; i <= max; i++) {
            if (map.containsKey(i)) {
                dp[i] += map.getOrDefault(i - 1, 0) * (i - 1);
                dp[i] += map.getOrDefault(i + 1, 0) * (i + 1);
            }
        }
        int min1 = dp[1], min2 = dp[2];
        int res = Math.min(min1, min2);
        for (int i = 3; i <= max; i++) {

        }
        return res;
    }

}
