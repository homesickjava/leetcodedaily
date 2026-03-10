package oct;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Class904 {

    public static void main(String[] args) {
        int fruits[] = new int[]{1,0,29,29,29,29,29,29,0,0,29,8,8,29,8,29,8,8,15,8,8,15,15,8,15,15,8,8,7,5};
        System.out.println(totalFruit(fruits));
    }

    public static int totalFruit(int[] fruits) {
        int n = fruits.length;
        int max = 1;
        int set[] = new int[2];
        int seti = 0;
        set[0]++;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(fruits[0], set[0]);
        for (int i = 1; i < n; i++) {
            if (fruits[i] == fruits[i-1]) {
                set[seti % 2]++;
                map.put(fruits[i], map.get(fruits[i]) + 1);
            } else {
                if (map.containsKey(fruits[i]) || map.size() < 2) {
                    if (map.size() < 2) {
                        set[(++seti) % 2]++;
                        map.put(fruits[i], set[seti % 2]);
                    } else {
                        map.put(fruits[i], map.get(fruits[i]) + 1);
                        set[(seti % 2) == 1 ? 0 : 1]++;
                    }
                } else {
                    set[(++seti) % 2] = 0;
                    set[seti % 2]++;
                    int j = i - 1;
                    set[(seti % 2) == 1 ? 0 : 1] = 1;
                    while (j >= 1) {
                        if (fruits[j] == fruits[j - 1]) {
                            set[(seti % 2) == 1 ? 0 : 1]++;
                            j--;
                        } else {
                            break;
                        }
                    }
                    Set<Integer> kset = map.keySet();
                    int delk = 0;
                    for (int k : kset) {
                        if (k != fruits[i - 1]) {
                            delk = k;
                        }
                    }
                    map.remove(delk);
                    map.put(fruits[i], set[seti%2]);
                }
            }
            max = Math.max(max, set[0] + set[1]);
        }
        return max;
    }



}
