package sep;

public class Race9184 {

    public static void main(String[] args) {

    }


    public int[] sumPrefixScores(String[] words) {
        int ans[] = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            ans[i] = s.length();
            char arr[] = s.toCharArray();
            int l = 0;
            int r = l + 1;
            while (r < arr.length) {
                String sub = s.substring(0, r + 1);

            }
        }
        return null;
    }


}
