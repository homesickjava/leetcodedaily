package lc202404.window;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Class1040 {

    public static void main(String[] args) {
        int[] stones = new int[]{6,5,10,13,14};
        int[] ans = numMovesStonesII(stones);
        System.out.println(ans[0] + "," + ans[1]);
    }

    public static int[] numMovesStonesII(int[] stones) {
        Arrays.sort(stones);
        int N = stones.length;
        int min = N, max = 0, sum = 0;
        boolean first = false, last = false;
        List<Integer> ilist = new ArrayList<>();
        for (int i = 1; i < N; i++) {
            if (stones[i] - stones[i - 1] == 1) continue;
            else {
                if (i == 1) {
                    first = true;
                } else if (i == N - 1) {
                    last = true;
                }
                min = Math.min(min, stones[i] - stones[i - 1] - 1);
                max = Math.max(max, stones[i] - stones[i - 1] - 1);
                sum += stones[i] - stones[i - 1] - 1;
                ilist.add(i);
            }
        }
        if (max == min && max == sum) {
            if (max == 1)
                return new int[]{1, 1};
            else {
                if (first || last)
                    return new int[]{2, max};
                else {
                    int idx = ilist.get(0);
                    min = Math.min(Math.min(max, N - idx - 1), idx - 0 + 1);
                    return new int[]{min, max};
                }
            }
        } else {
            min = 0;
            int idx = 0;
            for (int i = 0; i < ilist.size(); i++) {
                idx = ilist.get(i);
                if (i == 0) min += idx;
                else min += idx - ilist.get(i - 1) - 1;
            }
            min += N - idx;
            min = Math.min(min, sum);
            return new int[]{min, sum};
        }
    }


}
