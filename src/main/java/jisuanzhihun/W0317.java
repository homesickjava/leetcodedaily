package jisuanzhihun;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class W0317 {

    public static void main(String[] args) {

//        System.out.println(isSubstringPresent("abcd"));

//        System.out.println(countSubstrings("zzz", 'z'));

        System.out.println(minimumDeletions("yyyyy", 0));
    }


    public static int minimumDeletions(String word, int k) {
        int cnt[] = new int[26];
        for (int i = 0; i < word.length(); i++) {
            cnt[word.charAt(i) - 'a']++;
        }
        int subtra = 0, min = Integer.MAX_VALUE;
        for (int base = 0; base < word.length(); base++) {
            for (int i = 0; i < 26; i++) {
                if (cnt[i] > 0) {
                    if (cnt[i] == word.length()) return 0;
                    if (cnt[i] < base) {
                        subtra += cnt[i];
                    } else {
                        if (cnt[i] >= base && cnt[i] <= (k + base)) continue;
                        else {
                            subtra += cnt[i] - (k + base);
                        }
                    }
                }
            }
            min = Math.min(min, subtra);
            subtra = 0;
        }
        return min;
    }

    public static long countSubstrings(String s, char c) {
        long cnt = 0l;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c)
                cnt++;
        }
        if(cnt == 1) return 1l;
        return cnt % 2 == 0 ?
                (long) ((cnt + 1) * (cnt / 2)) :
                (long) ((cnt + 1) * ((cnt - 1) / 2) + ((cnt + 1) / 2));
    }


    public static boolean isSubstringPresent(String s) {
        for (int i = 0; i + 1 < s.length(); i++) {
            String ss = s.substring(i, i + 2);
            StringBuilder sb = new StringBuilder(ss);
            if (s.indexOf(sb.reverse().toString()) >= 0)
                return true;
        }
        return false;
    }

}
