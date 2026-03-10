package oct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race10154 {

    public static void main(String[] args) {
        int nums[] = new int[]{6,2,2,2,6};
        int edges[][] = new int[][] {{0,1},{1,2},{1,3},{3,4}};
        System.out.println(componentValue(nums, edges));
    }

    public static int componentValue(int[] nums, int[][] edges) {
        if (edges == null || edges.length == 0 || nums.length == 0 || nums == null) {
            return 0;
        }
        int n = nums.length;
        int sum = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            sum += nums[i];
            max = Math.max(max, nums[i]);
        }
        List<Integer> candidate = new ArrayList<>();
        if (sum % max == 0) {
            int avg = sum / max;

            candidate.add(sum / max);
        } else {
            for (int edge[] : edges) {
                if (nums[edge[0]] + nums[edge[1]] > max && sum % (nums[edge[0]] + nums[edge[1]]) == 0) {
                    candidate.add(sum / (edge[0] + edge[1]));
                }
            }
        }
        Collections.sort(candidate);
        for (int i = 0; i < candidate.size(); i++) {
            int avg = candidate.get(i);
            int count = n % avg == 0 ? n / avg : (n / avg + 1);
            return count;
        }
        return candidate.get(0);
    }


}
