package july.daily;

import java.util.ArrayList;
import java.util.List;

public class Class1408 {

    public static void main(String[] args) {
        String []words = new String[]{"leetcoder","leetcode","od","hamlet","am"};
        List<String> ans = stringMatching(words);
        for (String s : ans)
            System.out.println(s);
    }

    public static List<String> stringMatching(String[] words) {
        List<String> ans = new ArrayList<>();
        int n = words.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && words[j].contains(words[i])) {
                    ans.add(words[i]);
                    break;
                }
            }
        }
        return ans;
    }



}
