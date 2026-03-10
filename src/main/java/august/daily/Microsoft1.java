package august.daily;

import java.util.*;

public class Microsoft1 {

    public static void main(String[] args) {
        System.out.println(fillhole("x.x.xxx.…x", 14));
    }

    public static int fillhole(String road, int budget) {
        Map<Integer, Integer> map = new HashMap<>();
        int len = 0;
        int L = -1;
        int R = -1;
        for (int i = 0; i < road.length(); i++) {
            if (road.charAt(i) == 'x') {
                if (L == -1) {
                    L = i;
                    R = i;
                }
                else {
                    R++;
                }
                len = R - L + 1;
                map.put(L, len);
            } else {
                if (L != -1 && R != -1) {
                    len = R - L + 1;
                    map.put(L, len);
                }
                L = -1;
                R = -1;
            }
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        int file = 0;
        for (int k : finalMap.keySet()) {
            int idx = k;
            budget -= 1;
            while (budget > 0 && idx < map.get(k) + k) {
                budget--;
                idx++;
                file++;
            }
        }
        return file;
    }
}
