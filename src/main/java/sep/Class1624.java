package sep;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class1624 {

    public static void main(String[] args) {
        System.out.println(maxLengthBetweenEqualCharacters("mgntdygtxrvxjnwksqhxuxtrv"));
    }

    public static int maxLengthBetweenEqualCharacters(String s) {
        Map<Character, int[]> map = new HashMap<>();
        int max = -1;
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                int[] varr = new int[2];
                varr[0] = i;
                varr[1] = -1;
                map.put(s.charAt(i), varr);
            } else {
                int[] varr = map.get(s.charAt(i));
                int len = 0;
                if (varr[1] == -1) {
                    len = i - varr[0] - 1;
                } else {
                    len = varr[1] + (i - varr[0]);
                }
                varr[0] = i;
                varr[1] = len;
                map.put(s.charAt(i), varr);
                max = Math.max(max, len);
            }
        }
        return max;
    }

}
