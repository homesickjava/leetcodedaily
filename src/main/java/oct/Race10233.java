package oct;

import java.util.Arrays;

public class Race10233 {

    public static void main(String[] args) {
        int []nums = new int[]{735103,366367,132236,133334,808160,113001,49051,735598,686615,665317,999793,426087,587000,649989,509946,743518};
        int []cost = new int[]{724182,447415,723725,902336,600863,287644,13836,665183,448859,917248,397790,898215,790754,320604,468575,825614};
        System.out.println(minCost(nums, cost));
    }

    public static long minCost(int[] nums, int[] cost) {
        int n = nums.length;
        Integer index[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            index[i] = i;
        }
        Arrays.sort(index, (a, b) -> nums[a] - nums[b]);
        long min = 0, cur = 0, sum = 0;
        for (int i = 0; i < n; sum += cost[i++]) {
            min = cur += (long)(nums[i] - nums[index[0]]) * cost[i];
        }
        for (int i = 1; i < n; i++) {
            sum -= 2 * cost[index[i - 1]];
            long tmp = nums[index[i]] - nums[index[i - 1]];
            cur -= sum * tmp;
            min = Math.min(min, cur);
//            min = Math.min(min, cur -= (sum -= 2 * cost[index[i - 1]]) * (nums[index[i]] - nums[index[i - 1]]));
        }
        return min;
    }

    public static long minCost3(int[] nums, int[] cost) {
        Integer[] index = new Integer[nums.length];
        for (int i = 0; i < nums.length; i++) {
            index[i] = i;
        }
        Arrays.sort(index, (o, p) -> nums[o] - nums[p]);
        long min = 0, curr = 0, sum = 0;
        for (int i = 0; i < nums.length; sum += cost[i++]) {
            min = curr += (long) (nums[i] - nums[index[0]]) * cost[i];
        }
        for (int i = 1; i < index.length; i++) {
            min = Math.min(min, curr -= (sum -= 2 * cost[index[i - 1]]) * (nums[index[i]] - nums[index[i - 1]]));
        }
        return min;
    }

    public static long minCost2(int[] nums, int[] cost) {
        int n = nums.length;
        long jobs[][] = new long[n][];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            jobs[i] = new long[]{nums[i], cost[i]};
            sum += nums[i];
        }
        long avg = sum % n == 0 ? sum / n : (sum/n)+1;
        long min = Long.MAX_VALUE;
        long minNum = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (Math.abs(jobs[i][0] - avg) < min) {
                minNum = jobs[i][0];
            }
            min = Math.min(min, Math.abs(jobs[i][0] - avg));
        }
        avg = minNum;
        long max = 0L;
        long maxNum = 0L;
        for (int i = 0; i < n; i++) {
            if (Math.abs(jobs[i][0] - avg) * jobs[i][1] >= max) {
                maxNum = jobs[i][0];
            }
            max = Math.max(max, Math.abs(jobs[i][0] - avg) * jobs[i][1]);
        }
        long numC[] = new long[n];
        numC[0] = Math.abs(jobs[0][0] - maxNum) * jobs[0][1];
        for (int i = 1; i < n; i++) {
            numC[i] = numC[i - 1] + Math.abs(jobs[i][0] - maxNum) * jobs[i][1];
        }
        return numC[n - 1];
    }

}
