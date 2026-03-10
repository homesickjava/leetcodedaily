package july.daily;

import java.util.HashMap;

public class WordFilter745 {

    public static void main(String[] args) {
        String[] words = new String[]{"apple"};
        WordFilter745 obj = new WordFilter745(words);
        System.out.println(obj.f("a", "a"));
    }

    HashMap<String, Integer> map;
    public WordFilter745(String[] words) {
        map = new HashMap<>();
        for (int j = 0; j < words.length; j++) {
            String s = words[j];
            for (int i = 1; i < s.length(); i++) {
                String ss = s.substring(0, i);
                if (!map.containsKey(ss))
                    map.put(ss, j);
                else {
                    int v = map.get(ss) > j ? map.get(ss) : j;
                    map.put(ss, v);
                }
                int sufidx = s.length() - i - 1;
                String suf = s.substring(sufidx);
                if (!map.containsKey(suf))
                    map.put(suf, j);
                else {
                    int v = map.get(suf) > j ? map.get(suf) : j;
                    map.put(suf, v);
                }
            }
        }
    }

    public int f(String pref, String suff) {
        if (map.containsKey(pref) && map.containsKey(suff) && map.get(pref) == map.get(suff)) {
            return map.get(pref);
        } else {
            return -1;
        }
    }

    /** 超时，采用其他方法：线段树
    String[] words;
    public WordFilter745(String[] words) {
        this.words = words;
    }

    public int f(String pref, String suff) {
        int maxidx = -1;
        for (int i = 0; i < words.length; i++) {
            String s = words[i];
            if (s.indexOf(pref)==0 && s.indexOf(suff)==s.length()-suff.length()) {
                maxidx = Math.max(maxidx, i);
            }
        }
        return maxidx;
    }
    */
}
