package dec.weekly.lc;

public class W12181 {

    public static void main(String[] args) {
        String words[] = new String[]{"nba","cba","dba"};
        System.out.println(similarPairs(words));
    }

    public static int similarPairs(String[] words) {
        int ans = 0;
        for (int i = 0; i < words.length; i++) {
            for (int j = i + 1; j < words.length; j++) {
                String s1 = words[i];
                int arr1[] = new int[26];
                StringBuilder sb1 = new StringBuilder();
                for (int k = 0; k < s1.length(); k++) {
                    if (arr1[s1.charAt(k) - 'a'] == 0) {
                        arr1[s1.charAt(k) - 'a']++;
                    }
                }
                for (int k = 0; k < 26; k++) {
                    if (arr1[k] == 1) sb1.append((char)(k + 'a'));
                }
                String s2 = words[j];
                int arr2[] = new int[26];
                StringBuilder sb2 = new StringBuilder();
                for (int k = 0; k < s2.length(); k++) {
                    if (arr2[s2.charAt(k) - 'a'] == 0) {
                        arr2[s2.charAt(k) - 'a']++;
                    }
                }
                for (int k = 0; k < 26; k++) {
                    if (arr2[k] == 1) sb2.append((char)(k + 'a'));
                }
                if (sb1.toString().equals(sb2.toString())) {
                    ans++;
                }
            }
        }
        return ans;
    }


}
