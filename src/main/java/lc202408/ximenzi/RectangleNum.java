package lc202408.ximenzi;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RectangleNum {

    public static void main(String[] args) {

    }

    public static void minKVMap(){
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1,93);
        map.put(10,55);
        map.put(15,30);
        map.put(20,19);
        map.put(23,11);
        map.put(30,2);
        int Min = Integer.MAX_VALUE,key=0,value = 0;
        for (int k :map.keySet()) {
            int v = map.get(k);
            if (Min > Math.abs(k - v)) {
                key = k; value = v;
                Min = Math.abs(k - v);
            }
        }
        System.out.println(key + " " + value);
    }

    public static void nullConcurrentHashMap(){
        //ConcurrentHashMap : key 和 value都不允许为Null
        //HashMap : key 和 value都可以为Null
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
        map.put(null, null);
        map.put("qinyi", 555);
        for (String k : map.keySet()) {
            System.out.println(k + " " + map.get(k));
        }
    }

    public int solution(int n) {
        // 在这?写代码
        if (n == 1) return 1;
        if (n == 2) return 5;
        if (n % 2 == 1)
            return ((1 + n) * 2 - (1 + n) / 2) * 4 - ((1 + n) * 2 - (1 + n) / 2);
        else
            return (1 + n) * 2 * 4 - ((1 + n) * 2);
    }
}
