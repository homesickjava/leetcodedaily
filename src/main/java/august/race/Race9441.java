package august.race;

import java.util.HashMap;
import java.util.Map;

public class Race9441 {

    public static void main(String[] args) {
        int[] dist = new int[]{1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
        System.out.println(checkDistances("aa", dist));
    }

    public static boolean checkDistances(String s, int[] distance) {
        char arr[] = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                map.put(arr[i], i);
            } else {
                if (distance[(int)(arr[i] - 'a')] != (i - map.get(arr[i]) - 1)) {
                    return false;
                }
            }
        }
        return true;
    }


}
