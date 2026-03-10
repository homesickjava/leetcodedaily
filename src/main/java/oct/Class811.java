package oct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class811 {

    public static void main(String[] args) {
        String cpdomains[] = new String[]{"900 google.mail.com", "50 yahoo.com", "1 intel.mail.com", "5 wiki.org"};
        List<String> ans = subdomainVisits(cpdomains);
        for (String s : ans)
            System.out.println(s);
    }

    public static List<String> subdomainVisits(String[] cpdomains) {
        List<String> ans = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for (String s : cpdomains) {
            String countS[] = s.split(" ");
            int count = Integer.parseInt(countS[0]);
            mapAdd(map, countS[1], count);
            String tmp = countS[1].substring(countS[1].indexOf(".") + 1);
            while (tmp.indexOf(".") >= 0) {
                mapAdd(map, tmp, count);
                tmp = tmp.substring(tmp.indexOf(".") + 1);
            }
            mapAdd(map, tmp, count);
        }
        for (String k : map.keySet()) {
            ans.add(map.get(k)+" "+k);
        }
        return ans;
    }

    public static void mapAdd(Map<String, Integer> map, String s, int count) {
        if (!map.containsKey(s)) {
            map.put(s, count);
        } else {
            map.put(s, map.get(s) + count);
        }
    }

}
