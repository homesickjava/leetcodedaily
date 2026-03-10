package jisuanzhihun;

import sep.Race9111;

import java.util.*;

public class Spring2024 {

    public static void main(String[] args) {
//        int nums[] = new int[]{3,2,1,4};
//        System.out.println(findNonMinOrMax(nums));

//        int [][]matrix = {{-1,0, 0, 2,2},
//                          {2, 0, 0, 2,1},
//                          {4, 3, 2, 1,1},
//                          {-1,-1,0, 2,4},
//                          {1, 0, 3,-1,0}};
//        int [][]matrix =
//                {       {2,-1,2,-1,2},
//                        {1,0,-1,2,-1},
//                        {2,-1,-1,-1,2},
//                        {2,1,2,-1,2},
//                        {0,1,0,0,0},
//                        {0,0,0,0,-1},
//                        {2,-1,2,2,0},
//                        {0,1,0,2,2},
//                        {2,2,0,1,-1}};
//        int [][]matrix = {{3,-1},{5,2}};
//        int [][]ans = modifiedMatrix(matrix);
//        System.out.println(ans);
//        int[][] mat = {{9,7,8},{4,6,5},{2,8,6}};
        int[][] mat = {{2,6,3,7,6,5},{1,5,7,3,5,6},{9,2,8,9,8,5},{8,5,8,7,1,7}};
        System.out.println(mostFrequentPrime(mat));
    }

    public static void initDp(String[][] dp, int[][] mat) {
        int N = mat.length, M = mat[0].length;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                dp[i][j] = String.valueOf(mat[i][j]);
            }
        }
    }

    public static boolean isPrime(int v) {
        for (int i = 2; i * i <= v; i++) {
            if (v % i == 0)
                return false;
        }
        return true;
    }

    public static int mostFrequentPrime(int[][] mat) {
        int N = mat.length, M = mat[0].length;
        String[][] dp = new String[N][M];
        initDp(dp, mat);
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                int t = j + 1;
                while (t < M) {
                    dp[i][t] = dp[i][t - 1] + mat[i][t];
                    map.put(dp[i][t], map.getOrDefault(dp[i][t], 0) + 1);
                    t++;
                }
                t = j - 1;
                while (t >= 0) {
                    dp[i][t] = dp[i][t + 1] + mat[i][t];
                    map.put(dp[i][t], map.getOrDefault(dp[i][t], 0) + 1);
                    t--;
                }
                t = i + 1;
                while (t < N) {
                    dp[t][j] = dp[t - 1][j] + mat[t][j];
                    map.put(dp[t][j], map.getOrDefault(dp[t][j], 0) + 1);
                    t++;
                }
                t = i - 1;
                while (t >= 0) {
                    dp[t][j] = dp[t + 1][j] + mat[t][j];
                    map.put(dp[t][j], map.getOrDefault(dp[t][j], 0) + 1);
                    t--;
                }
                int p = i + 1, q = j + 1;
                while (p < N && q < M) {
                    dp[p][q] = dp[p - 1][q - 1] + mat[p][q];
                    map.put(dp[p][q], map.getOrDefault(dp[p][q], 0) + 1);
                    p++;q++;
                }
                p = i - 1; q = j - 1;
                while (p >= 0 && q >= 0) {
                    dp[p][q] = dp[p + 1][q + 1] + mat[p][q];
                    map.put(dp[p][q], map.getOrDefault(dp[p][q], 0) + 1);
                    p--;q--;
                }
                p = i - 1; q = j + 1;
                while (p >= 0 && q < M) {
                    dp[p][q] = dp[p + 1][q - 1] + mat[p][q];
                    map.put(dp[p][q], map.getOrDefault(dp[p][q], 0) + 1);
                    p--;q++;
                }
                p = i + 1; q = j - 1;
                while (p < N && q >= 0) {
                    dp[p][q] = dp[p - 1][q + 1] + mat[p][q];
                    map.put(dp[p][q], map.getOrDefault(dp[p][q], 0) + 1);
                    p++;q--;
                }
                initDp(dp, mat);
            }
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] == b[1] ? b[0] - a[0] : b[1] - a[1]);
        for (String s : map.keySet()) {
            int num = Integer.parseInt(s);
            pq.add(new int[]{num, map.get(s)});
        }
        int key = -1;
        while (!pq.isEmpty()) {
            int cur[] = pq.poll();
            if (isPrime(cur[0]) && cur[0] > 10) {
                return cur[0];
            }
        }
        return key;
    }

    public static int[][] modifiedMatrix(int[][] matrix) {
        int N = matrix.length, M = matrix[0].length;
        int ans[][] = new int[N][M];
        for (int i = 0; i < N; i++) {
            ans[i] = Arrays.copyOf(matrix[i], M);
        }
        int max[] = new int[M];
        int idx = 0;
        int i = 0;
        while (i < M) {
            int maxN = 0;
            for (int j = 0; j < N; j++) {
                maxN = Math.max(maxN, matrix[j][i]);
            }
            max[idx++] = maxN;
            i++;
        }
        for ( i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (matrix[i][j] == -1) {
                    ans[i][j] = max[j];
                }
            }
        }
        return ans;
    }

    public static int findNonMinOrMax(int[] nums) {
        int N = nums.length;
        if (N == 1 || N == 2) return -1;
        Arrays.sort(nums);
        return nums[N/2];
    }

}
