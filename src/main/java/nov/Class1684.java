package nov;


import oct.interview.microsoft.Class1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;

public class Class1684 {

    public static void main(String[] args) {
        String words[] = new String[]{"ad","bd","aaab","baa","badab"};
        System.out.println(countConsistentStrings("ab", words));
    }

    public static int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        Set<Character> setA = new HashSet<>();
        for (int i = 0; i < allowed.length(); i++) {
            setA.add(allowed.charAt(i));
        }
        for (String w : words) {
            Set<Character> setW = new HashSet<>();
            for (int i = 0; i < w.length(); i++) {
                setW.add(w.charAt(i));
            }
            if (setW.removeAll(setA) && setW.size() == 0) {
                count++;
            }
        }
        return count;
    }


}
