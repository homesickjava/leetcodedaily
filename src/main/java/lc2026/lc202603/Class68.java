package lc2026.lc202603;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class68 {

    public static void main(String[] args) {
        String words[] = new String[]{"Listen","to","many,","speak","to","a","few."};
        List<String> list = fullJustify(words, 6);
        for (String s : list) {
            System.out.println(s);
        }
    }

    public static List<String> fullJustify(String[] words, int maxWidth) {
        int N = words.length;
        List<String> ans = new ArrayList<>();
        int i = 0, j = 0;
        while (i < N) {
            int k = 0, space = 0, avg = 0;
            while (j < N && k + words[j].length() <= maxWidth) {
                k += words[j].length() + 1;
                j++;
            }
            k -= 1; //把最后一个空格去掉
            space = maxWidth - k;
            if (j - 1 - i > 0) {
                avg = space / (j - 1 - i);
            }
            int rest = maxWidth - avg * (j - 1 - i) - k;
            StringBuilder sb = new StringBuilder();
            for (int l = i; l < j; l++) {
                int len = 1 + avg;
                if(rest > 0) {
                    if (j - i == 1) {
                        len += rest;
                        rest = 0;
                    }
                    else {
                        len += 1;
                        rest--;
                    }
                }
                sb.append(words[l]).append(" ".repeat(len));
            }
            int LEN = sb.length();
            if (LEN > maxWidth) sb.delete(maxWidth, LEN);
            ans.add(sb.toString());
            i = j;
        }
        String last = ans.remove(ans.size() - 1);
        String[] split = last.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String s : split) {
            if (!s.isBlank()) sb.append(s).append(" ");
        }
        sb.delete(sb.length() - 1, sb.length());
        sb.append(" " .repeat(maxWidth - sb.length()));
        ans.add(sb.toString());
        return ans;
    }
}
