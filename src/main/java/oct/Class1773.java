package oct;

import java.util.ArrayList;
import java.util.List;

public class Class1773 {

    public static void main(String[] args) {
        List<List<String>> items = new ArrayList<>();
        List<String> i1 = new ArrayList<>();
        i1.add("phone");
        i1.add("blue");
        i1.add("pixel");
        List<String> i2 = new ArrayList<>();
        i2.add("computer");
        i2.add("silver");
        i2.add("lenovo");
        List<String> i3 = new ArrayList<>();
        i3.add("phone");
        i3.add("gold");
        i3.add("iphone");
        items.add(i1);
        items.add(i2);
        items.add(i3);
        System.out.println(countMatches(items, "color", "silver"));
    }

    public static int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int ans = 0;
        for (int i = 0; i < items.size(); i++) {
            if (ruleKey.equals("color")) {
                if (items.get(i).get(1).equals(ruleValue)) {
                    ans++;
                }
            } else if (ruleKey.equals("type")) {
                if (items.get(i).get(0).equals(ruleValue)) {
                    ans++;
                }
            } else {
                if (items.get(i).get(2).equals(ruleValue)) {
                    ans++;
                }
            }
        }
        return ans;
    }

}
