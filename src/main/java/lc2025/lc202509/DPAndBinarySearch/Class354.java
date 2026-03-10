package lc2025.lc202509.DPAndBinarySearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Class354 {

    public static void main(String[] args) {
        int envelopes[][] = {{1,3},{3,5},{6,7},{6,8},{8,4},{9,5}};
//                {{4,5},{4,6},{6,7},{2,3},{1,1}};
//                {{46,89},{46,90},{50,53},{52,68},{72,45},{77,81}};
//                {{2,100},{3,200},{4,300},{5,500},{5,400},{5,250},{6,370},{6,360},{7,380}};
//                {{1,3},{3,5},{6,7},{6,8},{8,4},{9,5}};
//                {{7,8},{12,16},{12,5},{1,8},{4,19},{3,15},{4,10},{9,16}};
        System.out.println(maxEnvelopes2(envelopes));
    }

    public static int maxEnvelopes(int[][] envelopes) {
        if (envelopes.length == 0) {
            return 0;
        }

        int n = envelopes.length;
        Arrays.sort(envelopes, new Comparator<int[]>() {
            public int compare(int[] e1, int[] e2) {
                if (e1[0] != e2[0]) {
                    return e1[0] - e2[0];
                } else {
                    return e2[1] - e1[1];
                }
            }
        });

        int[] f = new int[n];
        Arrays.fill(f, 1);
        int ans = 1;
        for (int i = 1; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                if (envelopes[j][1] < envelopes[i][1]) {
                    f[i] = Math.max(f[i], f[j] + 1);
                }
            }
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }

    public static int maxEnvelopes2(int[][] envelopes) {
        int N = envelopes.length;
        if (N == 0) {
            return 0;
        }
        List<Integer> f = new ArrayList<Integer>();
        Arrays.sort(envelopes, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                if (o1[0] != o2[0]) {
                    return o1[0] - o2[0];
                } else  {
                    return o2[1] - o1[1];
                }
            }
        });
        f.add(envelopes[0][1]);
        for (int i = 1; i < N; i++) {
            int num = envelopes[i][1];
            if (f.get(f.size() - 1) < num) {
                f.add(num);
            } else {
                int k = binarySearch(f, num);
                f.set(k, num);
            }
        }
        return f.size();
    }

    public static int binarySearch(List<Integer> f, int target) {
        int l = 0, r = f.size() - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (f.get(mid) < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

}
