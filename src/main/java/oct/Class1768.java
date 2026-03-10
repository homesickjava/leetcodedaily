package oct;

public class Class1768 {

    public static void main(String[] args) {
        System.out.println(mergeAlternately("ab", "pqrs"));
    }

    public static String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int n1 = word1.length();
        int n2 = word2.length();
        String s = n1 <= n2 ? word1 : word2;
        String res = word1.length() == word2.length() ? "" : s == word1 ? word2.substring(s.length()) :
                word1.substring(s.length());
        for (int i = 0; i < s.length(); i++) {
            sb.append(word1.charAt(i)).append(word2.charAt(i));
        }
        sb.append(res);
        return sb.toString();
    }

}
