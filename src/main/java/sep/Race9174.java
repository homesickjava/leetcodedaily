package sep;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Race9174 {

    public static void main(String[] args) {
        int[][] trans = new int[][]{{7,2},{0,10},{5,0},{4,1},{5,8},{5,9}}; //{{3,0},{0,3}};
        System.out.println(minimumMoney(trans));
    }

    public static long minimumMoney(int[][] transactions) {
        List<int []> list = new ArrayList<>();
        for (int kk[] : transactions) {
            list.add(kk);
        }
        Collections.sort(list, new MyComparator());
        long rest = 0l;
        long ans = 0l;
        for (int []ar : list) {
            if (rest < ar[0]) {
                rest = ar[0] - rest;
                ans += rest;
            }
            rest = rest - ar[0] + ar[1];
        }
        return ans;
    }

    static class MyComparator implements Comparator<int []> {
        @Override
        public int compare(int[] o1, int[] o2) {
            return o1[1] == o2[1] ? o2[0] - o1[0] : o1[1] - o2[1];
        }
    }

}
