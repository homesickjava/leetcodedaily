package dec.daily;

public class Class1754 {

    public static void main(String[] args) {
        System.out.println(largestMerge("cabaa", "bcaaa"));
    }

    public static String largestMerge(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int idx1 = 0, idx2 = 0;
        while (idx1 < word1.length() || idx2 < word2.length()) {
            if (idx1 == word1.length()) {
                sb.append(word2.substring(idx2));
                break;
            }
            if (idx2 == word2.length()) {
                sb.append(word1.substring(idx1));
                break;
            }
            if (word1.charAt(idx1) > word2.charAt(idx2)) {
                sb.append(word1.charAt(idx1));
                ++idx1;
            } else {
                sb.append(word2.charAt(idx2));
                ++idx2;
            }
        }
        return sb.toString();
    }


}
