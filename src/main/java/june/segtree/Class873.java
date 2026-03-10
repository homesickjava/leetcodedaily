package june.segtree;

import java.util.HashMap;
import java.util.Map;

public class Class873 {

    public static void main(String[] args) {
        Class873 obj = new Class873();
        int arr[] = new int[]{2, 4, 7, 8, 9, 10, 14, 15, 18, 23, 32, 50};
//        int arr[] = new int[] {1,2,3,4,5,6,7,8};
//        int arr[] = new int[]{1,3,5};
        System.out.println(obj.lenLongestFibSubseq3(arr));
    }

    public int lenLongestFibSubseq3(int[] arr) {
        //存储数组元素
        //同时数组元素也是斐波那契数列的差值
        Map<Integer, Integer> substractMap = new HashMap<>();
        int index = 0;
        for (int i : arr)
            substractMap.put(i, index++);

        int n = arr.length;
        int [][]dp = new int[n][n];
        int max = 0;
        for (int i = 2; i < arr.length; i++) {
            for (int j = i-1; j >=0 ; j--) {
                int k = substractMap.getOrDefault(arr[i]-arr[j], -1);
                if (k >= 0 && k < j) {
                    dp[i][j] = Math.max(dp[j][k]+1, 3);
                    max = Math.max(dp[i][j], max);
                }
            }
        }
        return max;
    }

    public int lenLongestFibSubseq2(int[] arr) {
        int n = arr.length;
        int dp[][] = new int[n][n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                for (int k = i-1; k >=0 ; k--) {
                    if (arr[k] + arr[i] == arr[j]) {
                        dp[i][j] = Math.max(dp[k][i] + 1, 3);
                    }
                }
                max = Math.max(dp[i][j], max);
            }
        }
        return max;
    }

    public int lenLongestFibSubseq(int[] arr) {
        int max = 0;
        int ans = 0;
        ans = process(arr, 0, 1, 2, max, ans);
        for (int i = 1; i < arr.length; i++) {
            int maxi = 0;
            ans = Math.max(ans, process(arr, i, i + 1, i + 2, maxi, ans));
        }
        if (ans > 0)
            return ans + 2;
        else
            return 0;
    }


    public int process(int[] arr, int s, int e, int n, int max, int ans) {
        if (n >= arr.length) {
            ans = Math.max(ans, max);
            return ans;
        }
        int sum = arr[s] + arr[e];
        if (sum == arr[n]) {
            //++max
            ans = Math.max(process(arr, e, n, n + 1, ++max, ans), process(arr, s, e+1, e+2, 0, ans));
        } else if (sum > arr[n]) {
            ans = Math.max(ans, process(arr, s, e, n + 1, max, ans));
        } else {
            //搜集答案  -- ans = Math.max(ans, max)
            ans = Math.max(ans, max);
            ans = Math.max(ans, process(arr, s, e + 1, e + 2, 0, ans));
        }
        return ans;
    }
}