package dec.weekly.lc;

public class W12041 {

    public static void main(String[] args) {
        System.out.println(isCircularSentence("Leetcode is cool"));
    }

    public static boolean isCircularSentence(String sentence) {
        int n = sentence.length();
        char f = sentence.charAt(0);
        if (f != sentence.charAt(n - 1)) return false;
        String str[] = sentence.split(" ");
        for (int i = 1; i < str.length; i++) {
            if (str[i].charAt(0) != str[i - 1].charAt(str[i - 1].length() - 1)) return false;
        }
        return true;
    }

}
