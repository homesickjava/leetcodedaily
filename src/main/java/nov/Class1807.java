package nov;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Class1807 {

    public static void main(String[] args) {
        String s = "(name)is(age)yearsold";
        List<List<String>> list = new ArrayList<>();
        List<String> l1 = new ArrayList<>();
        l1.add("name");
        l1.add("bob");
        list.add(l1);
        List<String> l2 = new ArrayList<>();
        l2.add("age");
        l2.add("two");
        list.add(l2);
        System.out.println(evaluate(s, list));
    }

    public static String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < knowledge.size(); i++) {
            map.put("("+knowledge.get(i).get(0)+")", knowledge.get(i).get(1));
        }
        StringBuilder ans = new StringBuilder();
        char arr[] = s.toCharArray();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '(') {
                StringBuilder key = new StringBuilder();
                while (arr[i] != ')')
                    key.append(arr[i++]);
                key.append(arr[i]);
                ans.append(map.get(key.toString()) == null ? "?" : map.get(key.toString()));
            } else {
                ans.append(arr[i]);
            }
        }
//        int i = s.indexOf("(");
//        int j = s.indexOf(")", i) + 1;
//        for (; i >= 0 && j > 0 ;) {
//            String key = s.substring(i, j);
//            s = s.replace(key, map.get(key) == null
//                    ? "?"
//                    : map.get(key));
//            i = s.indexOf("(");
//            j = s.indexOf(")", i) + 1;
//        }
        return ans.toString();
    }

}
