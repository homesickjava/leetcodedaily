package lc202408;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class w0901 {

    public static void main(String[] args) {
//        System.out.println(checkTwoChessboards("d1", "h4"));
//        int[][] query = new int[][]{{1,2},{3,4},{2,3},{-3,0}};
//        int[] ans = resultsArray(query, 2);
//        for (int k : ans) System.out.println(k);
        List<Long> arr = new ArrayList<>();
        arr.add(3L);arr.add(2L);arr.add(1L);arr.add(3L);
        List<Long> res = arraychallenge(arr);
        for (long t : res) System.out.println(t);
    }

    public static List<Long> arraychallenge(List<Long> arr) {
        //3 2 1 3
        List<Long> res = new ArrayList<>();
        long sum = 0;
        for(int i=0;i<arr.size();i++) {
            if (i > 0) sum += arr.get(i - 1);
            if (i == 0) {
                res.add(0L);
                continue;
            }
            res.add(arr.get(i) * i - sum);
        }
        return res;
    }

    public static int[] resultsArray(int[][] queries, int k) {
        int N = queries.length;
        int[] result = new int[N];
        int[] arr = new int[N];
        Arrays.fill(arr, Integer.MAX_VALUE);
        Integer id[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int dis = 0;
        for (int i = 0; i < N; i++) {
            int[] q = queries[i];
            dis = Math.abs(q[0]) + Math.abs(q[1]);
            arr[i] = dis;
            Arrays.sort(id, (a , b) -> arr[a] - arr[b]);
            pq.add(dis);
            if (i + 1 < k) {
                result[i] = -1;
            } else {
                result[i] = arr[id[k-1]];
            }
        }
        return result;
    }

    public static boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int x = (int)(coordinate1.charAt(0) - 'a');
        int y = (int)(coordinate1.charAt(1) - '0');
        int m = (int)(coordinate2.charAt(0) - 'a');
        int n = (int)(coordinate2.charAt(1) - '0');
        int color1 = 0, color2 = 0;
        if ((x % 2 == 0 && y % 2 == 1) || (x % 2 == 1 && y % 2 == 0)) color1 = 1;
        if ((m % 2 == 0 && n % 2 == 1) || (m % 2 == 1 && n % 2 == 0)) color2 = 1;
        return color1 == color2;

    }



}
