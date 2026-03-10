package june.segtree;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Secrete {

    public static void main(String[] args) {
        String key = "eljuxhpwnyrdgtqkviszcfmabo";
        String msg = "zwx hnfx lqantp mnoeius ycgk vcnjrdb";
        System.out.println(decodeMessage(key, msg));
    }

    public static String decodeMessage(String key, String message) {
        Set<Character> set = new HashSet<>();
        Map<Character, Character> map = new HashMap<>();
        Map<Character, Character> map2 = new HashMap<>();
        char[] arr = key.toCharArray();
        int k = 97;
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i])) {
                if (arr[i] == ' ') {
                    map.put(' ', ' ');
                    map2.put(' ', ' ');
                    continue;
                } else {
                    map.put(arr[i], (char) k);
                    map2.put((char) k, arr[i]);
                    k++;
                }
            }
        }
        char msg[] = message.toCharArray();
        char ans[] = new char[msg.length];
        for (int i = 0; i < msg.length; i++) {
            char c = msg[i];
            ans[i] = map.get(c) == null? ' ': map.get(c);
        }
        return String.valueOf(ans);
    }
}
