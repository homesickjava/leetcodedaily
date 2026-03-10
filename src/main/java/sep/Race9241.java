package sep;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Race9241 {



    public static int temperatureTrend(int[] temperatureA, int[] temperatureB) {
        int L = 0;
        int R = 0;
        int len = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(1, 1);
        map.put(-1, 1);
        map.put(0, 1);
        for (int i = 0; i < temperatureA.length - 1; i++) {
            if (temperatureA[i + 1] > temperatureA[i]) {
                R++;
                len = R - L;
                map.put(1, Math.max(R - L, len));
            }
        }
        return -1;
    }

    public int temperatureTrend2(int[] temperatureA, int[] temperatureB) {
        int ans = 1;
        int L = 0;
        int R = 0;
        int max = 0;
        int res = 0;
        Map<Integer, Integer> mapA = new HashMap<>();
        for (int i = 1; i < temperatureA.length; i++) {
            R = i;
            if (temperatureA[R] - temperatureA[L] > 0) {
                R++;
                L++;
                ans++;
                if (!mapA.containsKey(1)) {
                    mapA.put(1, ans);
                } else {
                    mapA.put(1, mapA.get(1)+1);
                }
            } else if (temperatureA[R] - temperatureA[L] < 0){

            }
            max = Math.max(max, ans);
        }
        res = Math.max(res, max);

        L = 0;
        R = 0;
        for (int i = 1; i < temperatureA.length; i++) {
            R = i;
            if (temperatureA[R] - temperatureA[L] < 0 && temperatureB[R] - temperatureB[L] < 0) {
                R++;
                L++;
                ans++;
            }
            max = Math.max(max, ans);
        }
        res = Math.max(res, max);

        L = 0;
        R = 0;
        for (int i = 1; i < temperatureA.length; i++) {
            R = i;
            if (temperatureA[R] - temperatureA[L] == 0 && temperatureB[R] - temperatureB[L] == 0) {
                R++;
                L++;
                ans++;
            }
            max = Math.max(max, ans);
        }
        res = Math.max(res, max);

        return res;
    }

}
