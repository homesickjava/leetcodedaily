package lc2025.lc202501;

import java.util.HashMap;
import java.util.Map;

public class MyCalendarTwo {

    public static void main(String[] args) {

    }

    static int L = 0, R = 1000000000;
    static Map<Integer, int[]> map = new HashMap<>();
    static Map<int[], Integer> map2 = new HashMap<>();
    int[] cnt;
    int[] count;

    public MyCalendarTwo() {
        mid(0, L, R);
        cnt = new int[map.size()];
        count = new int[R];
    }

    public static void mid(int i, int l, int r) {
        if (l < r) {
            int mid = (l + r) >> 1;
            map.put(i, new int[]{l, r});
            map2.put(new int[]{l, r}, i);
            mid(i << 1 + 1, l, mid);
            mid(i << 1 + 2, mid + 1, r);
        }
    }

    public boolean book(int startTime, int endTime) {
//        int mid = (startTime + endTime) >> 1;
//        int i = map2.get(new int[]{startTime, endTime});
//        if (cnt[i] > 2) {
//            return false;
//        } else {
//            cnt[i]++;
//            return true;
//        }
        for (int i = startTime; i < endTime; i++) {
            if (count[i] == 2) return false;
        }
        for (int i = startTime; i < endTime; i++) {
            count[i]++;
        }
        return true;
    }

}
