package july.daily;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Class884 {

    public static void main(String[] args) {
        String s1 = "s z z z s";
        String s2 = "s z ejt";
        String ans[] = uncommonFromSentences(s1, s2);
        for (String s : ans)
            System.out.println(s);
    }

    public static String[] uncommonFromSentences(String s1, String s2) {
        String arr1[] = s1.split(" ");
        String arr2[] = s2.split(" ");
        Set<String> set1 = new HashSet();
        Set<String> set2 = new HashSet();
        Set<String> dupSet = new HashSet<>();
        for (String s : arr1) {
            if (set1.contains(s)) {
                dupSet.add(s);
            }
            set1.add(s);
        }

        for (String s : arr2) {
            if (set2.contains(s)) {
                dupSet.add(s);
            }
            set2.add(s);
        }

        Set<String> resSet = new HashSet<>(set1);
        resSet.addAll(set2);
        Set<String> resSet2 = new HashSet<>(resSet);
        resSet.removeAll(set2);
        resSet2.removeAll(set1);
        resSet.addAll(resSet2);
        resSet.removeAll(dupSet);
        return resSet.toArray(new String[resSet.size()]);
    }


}
