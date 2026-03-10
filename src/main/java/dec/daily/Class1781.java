package dec.daily;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Class1781 {

    public static void main(String[] args) {
        System.out.println(beautySum("aabcbaa"));
    }

    public static int beautySum(String s) {
        char[] str = s.toCharArray();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < str.length; i++) {
            for (int j = i + 2; j < str.length + 1; j++) {
                list.add(s.substring(i, j));
            }
        }
        int sum = 0;
        for (String sub : list)
            sum += getBeautiSum(sub);
        return sum;
    }

    public static int getBeautiSum(String s) {
        int[] arr = new int[26];
        char[] str = s.toCharArray();
        int max = 0, min = 500;
        for (int i = 0; i < str.length; i++) {
            arr[str[i] - 'a']++;
        }
        for (int i = 0; i < str.length; i++) {
            max = Math.max(max, arr[str[i] - 'a']);
            min = Math.min(min, arr[str[i] - 'a']);
        }
        return max - min;
    }
}
