package dec.weekly.lc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DW12241 {



    public static void main(String[] args) {
        int[] forts = new int[]{-1,-1,1,-1,-1,0};
        System.out.println(captureForts(forts));
    }

    public static int captureForts(int[] forts) {
        int ans = 0;
        Map<Integer, List<Integer>> map = new HashMap<>();
        map.put(1, new ArrayList<>());
        map.put(0, new ArrayList<>());
        map.put(-1, new ArrayList<>());
        for (int i = 0; i < forts.length; i++) {
            map.get(forts[i]).add(i);
        }
        List<Integer> list1 = map.get(1);
        List<Integer> list2 = map.get(-1);
        for (int i = 0; i < list1.size(); i++) {
            out2:
            for (int j = 0; j < list2.size(); j++) {
                int num1 = list1.get(i);
                int num2 = list2.get(j);
                int L = Math.min(num1, num2);
                int R = Math.max(num1, num2);
                for (int k = 0; k < list2.size(); k++) {
                    if ((k != j && list2.get(k) >= L && list2.get(k) <= R)) {
                        continue out2;
                    }
                }
                for (int k = 0; k < list1.size(); k++) {
                    if ((k != i && list1.get(k) >= L && list1.get(k) <= R)) {
                        continue out2;
                    }
                }
                ans = Math.max(ans, Math.abs(list2.get(j) - list1.get(i)) - 1);
            }
        }
        return ans;
    }


}
