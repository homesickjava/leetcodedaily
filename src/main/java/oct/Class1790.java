package oct;

import java.util.ArrayList;
import java.util.List;

public class Class1790 {

    public static void main(String[] args) {
        System.out.println(areAlmostEqual("abcd", "dcba"));
    }

    public static boolean areAlmostEqual(String s1, String s2) {
        char arr1[] = s1.toCharArray();
        char arr2[] = s2.toCharArray();
        int N = arr1.length;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            if (arr1[i] != arr2[i]) {
                list.add(i);
            }
        }
        if (list.size() == 2) {
            int i = list.get(0);
            int j = list.get(1);
            char c = arr2[i];
            arr2[i] = arr2[j];
            arr2[j] = c;
            return s1.equals(String.valueOf(arr2));
        }
        return s1.equals(String.valueOf(arr2));
    }

}
