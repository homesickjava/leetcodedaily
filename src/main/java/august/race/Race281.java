package august.race;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Race281 {

    public static void main(String[] args) {
        int nums[] = new int[]{1,4,5,1,1,2,1,1,1};
        int queries[] = new int[]{5,10,21};
        int an[] = answerQueries(nums,queries);
        for (int k : an)
            System.out.println(k);
    }

    public static int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int results[] = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            for (; results[i] < nums.length && (queries[i] -= nums[results[i]]) >= 0; results[i]++) {
//                System.out.println(results[i]);
//                System.out.println(queries[i]);
            }
        }
        return results;
    }

    public static int[] answerQueries2(int[] nums, int[] queries) {
        int ans[] = new int[queries.length];
        Map<Integer, Integer> quemap = new HashMap<>();
        for (int i = 0; i < queries.length; i++) {
            quemap.put(queries[i], i);
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        quemap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByKey().reversed())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        for (int k : finalMap.keySet()) {
            int count = 0;
            int sum = 0;
            for (int i = 0; i < nums.length; i++) {
                if ((sum += nums[i]) <= k) {
                    ans[finalMap.get(k)] = Math.max(ans[finalMap.get(k)], count++);
                }
            }
        }
        return ans;
    }


}
