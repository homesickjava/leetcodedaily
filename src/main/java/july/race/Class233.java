package july.race;

import java.util.*;

public class Class233 {

    public static void main(String[] args) {
        Class233 obj = new Class233();
        long sta = System.currentTimeMillis();
        for (int i = 0; i < 50000; i++) {
            obj.change((int)Math.random() * 1000000, 1);
        }
        for (int i = 0; i < 50000; i++) {
            obj.find(1);
//            System.out.println(obj.find(1));
        }
        System.out.println(System.currentTimeMillis() - sta);
    }

    Map<Integer, PriorityQueue<Integer>> map;
    Map<Integer, Integer> map2;
    Map<Integer, Integer> map3;

    public Class233() {
        map = new HashMap<>();
        map2 = new HashMap<>();
        map3 = new HashMap<>();
    }

    public void change(int index, int number) {
        if (map2.containsValue(index)) {
            PriorityQueue<Integer> q = map.get(number);
            q.remove(index);
            map2.put(number, map.get(number).peek());
            return;
        }
        map2.put(number, index);
    }

    public int find(int number) {
        return map2.get(number);
    }

}






