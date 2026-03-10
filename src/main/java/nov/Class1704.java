package nov;

import java.util.HashSet;
import java.util.Set;

public class Class1704 {

    public static void main(String[] args) {
        System.out.println(halvesAreAlike("textbook"));
    }

    public static boolean halvesAreAlike(String s) {
        int num1 = 0, num2 = 0;
        Set<Character> set = new HashSet<>();
        set.add('a');set.add('e');set.add('i');set.add('o');set.add('u');
        set.add('A');set.add('E');set.add('I');set.add('O');set.add('U');
        for (int i = 0; i < s.length(); i++) {
            if (set.contains(s.charAt(i))) {
                if (i < s.length() / 2) {
                    num1++;
                } else {
                    num2++;
                }
            }
        }
        return num1 == num2;
    }

}
