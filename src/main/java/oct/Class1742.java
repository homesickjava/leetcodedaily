package oct;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Class1742 {

    public static void main(String[] args) {
//        int k = 143;
//        int sum = 0;
//        if (k > 10) {
//            while (k > 0) {
//                sum += k % 10;
//                k = k / 10;
//            }
//        }
//        System.out.println(sum);
        System.out.println(countBalls(5, 15));
    }

    public static int countBalls(int lowLimit, int highLimit) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = lowLimit; i <= highLimit ; i++) {
            int sum = 0;
            if (i > 9) {
                int j = i;
                while (j > 0) {
                    sum += j % 10;
                    j = j / 10;
                }
            } else {
                sum = i;
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        Map<Integer, Integer> finalMap = new LinkedHashMap<>();
        map.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .forEachOrdered(e->finalMap.put(e.getKey(), e.getValue()));
        int ans  = 0;
        for (int v : finalMap.values()) {
            ans = v;
            return ans;
        }
        return ans;
    }


}
