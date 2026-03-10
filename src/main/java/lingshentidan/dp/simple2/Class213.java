package lingshentidan.dp.simple2;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Class213 {

    public static void main(String[] args) {
        int[] num = new int[]{1,2,3,1};
        System.out.println(rob(num));
    }

    public static int rob(int[] nums) {
        int N = nums.length;
        Integer id[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        Arrays.sort(id, (a, b) -> nums[b] - nums[a]);
        int max = nums[id[0]];
        if (id[0] - 1 >= 0) nums[id[0] - 1] = 0;
        if (id[0] + 1 < N)  nums[id[0] + 1] = 0;
        for (int i = 1; i < N; i++) {
            if (Math.abs(id[i] - id[i - 1]) > 1) {
                max += nums[id[i]];
                if (id[i] - 1 >= 0) nums[id[i] - 1] = 0;
                if (id[i] + 1 < N) {
                    nums[id[i] + 1] = 0;
                } else {
                    nums[0] = 0;
                }
            }
        }
        return max;
    }

}
