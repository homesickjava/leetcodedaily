package july.race;

import java.util.HashMap;
import java.util.Map;

public class Race241 {

    public static void main(String[] args) {
        System.out.println(repeatedCharacter("abcdd"));
    }

    public static char repeatedCharacter(String s) {
        char[] arr = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (!map.containsKey(arr[i]))
                map.put(arr[i], 1);
            else
                return arr[i];
        }
        return 'k';
    }
}
