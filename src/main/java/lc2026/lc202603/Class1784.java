package lc2026.lc202603;

public class Class1784 {

    public static void main(String[] args) {
        System.out.println(checkOnesSegment("111111111111111000000000000000000"));
    }

    public static boolean checkOnesSegment(String s) {
        int i = 0;
        while (i < s.length() && s.charAt(i) == '1') i++;
        if (i == s.length()) return true;
        while (i < s.length() && s.charAt(i) == '0') i++;
        return i == s.length();
    }


}
