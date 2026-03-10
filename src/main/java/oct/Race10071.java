package oct;

import java.util.*;

public class Race10071 {

    public static void main(String[] args) {
        String[] demand = new String[]{"f","hgviab","gufaxc","hhmxq","i","zsjolkw","xhmrschkh","rkf","iqwopag"};
        System.out.println(minNumBooths(demand));
    }

    public static int minNumBooths(String[] demand) {
        if (demand == null || demand.length == 0) {
            return 0;
        }
        Map<Character, Integer> map = new HashMap<>();
        String s = demand[0];
        int ans = s.length();
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), 1);
            } else {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            }
        }
        //"ccluro","mmjhp","ln","ayoqwqtqrh","m","luhnsb","gyyy","auuksw"
        for (int i = 1; i < demand.length; i++) {
            String ks = demand[i];
            Map<Character, Integer> m = new HashMap<>();
            Map<Character, Integer> nm = new HashMap<>();
            int c = 0;
            for (int j = 0; j < ks.length(); j++) {
                if (!map.containsKey(ks.charAt(j))) {
                    ans++;
                    if (!m.containsKey(ks.charAt(j))) {
                        m.put(ks.charAt(j), 1);
                    } else {
                        m.put(ks.charAt(j), m.get(ks.charAt(j)) + 1);
                    }
                } else {
                    if (!nm.containsKey(ks.charAt(j))) {
                        nm.put(ks.charAt(j), 1);
                    } else {
                        nm.put(ks.charAt(j), nm.get(ks.charAt(j)) + 1);
                    }
                }
            }
            map.putAll(m);
            m.clear();
            for (char k : nm.keySet()) {
                if (nm.get(k) > map.get(k)) {
                    ans += nm.get(k) - map.get(k);
                    map.put(k, nm.get(k));
                }
            }
            nm.clear();
        }
        return ans;
    }


}
