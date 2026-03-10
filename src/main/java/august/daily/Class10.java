package august.daily;

import java.util.regex.Pattern;

public class Class10 {

    public static void main(String[] args) {
        System.out.println(Pattern.matches("ab*b", "abbb"));
        System.out.println(isMatch("aa", "a*"));
    }

    public static boolean isMatch(String s, String p) {
        return Pattern.matches(p,s);
    }



}
