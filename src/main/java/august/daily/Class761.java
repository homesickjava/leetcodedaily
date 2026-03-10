package august.daily;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Class761 {

    public static void main(String[] args) {
        System.out.println(makeLargestSpecial("11011000"));
    }


    public static String makeLargestSpecial(String s) {
        if (s.length() <= 2) {
            return s;
        }
        char arr[] = s.toCharArray();
        int n = s.length();
        List<String> sub = new ArrayList<>();
        int cnt = 0;
        int cur = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == '1') {
                cnt++;
            } else {
                cnt--;
                if (cnt == 0) {
                    sub.add("1" + makeLargestSpecial(s.substring(cur + 1, i)) + "0");
                    cur = i + 1;
                }
            }
        }
        Collections.sort(sub, (a, b) -> b.compareTo(a));
        StringBuilder sb = new StringBuilder();
        for (String str : sub) {
            sb.append(str);
        }
        return sb.toString();
    }


}
