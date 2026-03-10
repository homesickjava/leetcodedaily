package july.daily;

import java.util.*;

public class Class2343 {

    public static void main(String[] args) {
        String nums[] = new String[]{"64333639502","65953866768","17845691654","87148775908","58954177897","70439926174","48059986638","47548857440","18418180516","06364956881","01866627626","36824890579","14672385151","71207752868"};
        int [][]queries = new int[][]{{9,4},{6,1},{3,8},{12,9},{11,4},{4,9},{2,7},{10,3},{13,1},{13,1},{6,1},{5,10}};
        int ans[] = smallestTrimmedNumbers(nums, queries);
        for (int n : ans)
            System.out.println(n);
    }

    public static int[] smallestTrimmedNumbers(String[] nums, int[][] queries) {
        int n = queries.length;
        int ans[] = new int[n];
        int m = nums.length;
        for (int i = 0; i < n; i++) {
            int query[] = queries[i];
            long []num = new long[m];
            Map<Long, int[]> map2 = new HashMap<>();
            for (int j = 0; j < m; j++) {
                num[j] = Long.parseLong(nums[j].substring(nums[j].length() - query[1]));
                if (map2.containsKey(num[j])) {
                    map2.get(num[j])[j] = j;
                } else {
                    int []arr = new int[m];
                    arr[j] = j;
                    map2.put(num[j], arr);
                }
            }
            Arrays.sort(num);
            ans[i] = map2.get(num[query[0] - 1])[query[0] - 1];
        }
        return ans;
    }
}

