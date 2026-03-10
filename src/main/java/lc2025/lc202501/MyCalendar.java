package lc2025.lc202501;

import java.util.*;

public class MyCalendar {

    public static void main(String[] args) {
        MyCalendar cal = new MyCalendar();
        System.out.println(book(10, 20));
        System.out.println(book(15, 25));
        System.out.println(book(20, 30));
    }

    static int[] cnt = new int[100];
    static Map<Integer, int[]> map = new HashMap<>();
    static Map<Integer, Integer> map2 = new HashMap<>();
    static Map<Integer, List<Integer>> map3 = new HashMap<>();
    static int L = 0, R = 1000000000;

    public MyCalendar() {

    }

    public void buildTree(int i, int l, int r) {
        int mid = (l + r) >> 1;
        map.put(i, new int[]{l, r, 0});
        map2.put(i, l);
        List<Integer> list = map3.get(mid);
        if (list == null) list = new ArrayList<>();
        list.add(i);
        map3.put(mid, list);
        buildTree(i * 2 + 1, l, mid);
        buildTree(i * 2 + 2, mid + 1, r);
    }

    public static boolean book(int startTime, int endTime) {
        int mid = (startTime + endTime) >> 1;
        List<Integer> list = map3.get(mid);
        for (int i = 0; i < list.size(); i++) {
            int l = map2.get(list.get(i));
            if (l == startTime) {
                int []cnt = map.get(list.get(i));
                if (cnt[2] == 0) {
                    cnt[2]++;
                    return true;
                }
            }
        }
        return false;
    }

}
