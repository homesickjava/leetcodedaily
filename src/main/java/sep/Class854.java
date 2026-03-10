package sep;

public class Class854 {

    public static void main(String[] args) {
        System.out.println(kSimilarity("abac", "baca"));
    }

    public static int kSimilarity(String s1, String s2) {
        String orgin = s2 + s2;
        int L = 0;
        int len = s1.length();
        for (int i = 0; i < orgin.length(); i++) {
            char c1 = orgin.charAt(i);
            if (s1.charAt(0) == c1 && s1.charAt(len - 1) == orgin.charAt(i + len - 1)) {
                return i;
            }
        }
        return -1;
    }


}
