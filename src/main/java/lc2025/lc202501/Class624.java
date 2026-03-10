package lc2025.lc202501;

import java.util.List;
import java.util.PriorityQueue;

public class Class624 {

    public static void main(String[] args) {

    }

    public static int maxDistance(List<List<Integer>> arrays) {
        int max = 0, min = Integer.MAX_VALUE;
        int res = Integer.MIN_VALUE;
        for (int i = 0; i < arrays.size(); i++) {
            List<Integer> list = arrays.get(i);
            for (int k : list) {
                max = Math.max(max, k);
                min = Math.min(min, k);
            }
            res = Math.max(res, max - min);
        }
        return res;
    }
}
