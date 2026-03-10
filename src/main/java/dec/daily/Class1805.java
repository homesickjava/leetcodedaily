package dec.daily;

import java.util.HashSet;
import java.util.Set;

public class Class1805 {

    public static void main(String[] args) {
        System.out.println(numDifferentIntegers("gi851a851q8510v"));
    }

    public static int numDifferentIntegers(String word) {
        int i = 0, j = 0;
        char arr[] = word.toCharArray();
        int n = arr.length;
        Set<String> ans = new HashSet<>();
        for (; i < n && j < n; i++) {
            if (Character.isLowerCase(arr[i])) continue;
            j = i;
            while (j < n && !Character.isLowerCase(arr[j])) j++;
            while (i < j && arr[i] == '0') i++;
            ans.add(word.substring(i,j));
            i = j - 1;
        }
        if (i < j) ans.add(word.substring(i,j));
        return ans.size();
    }

    public static int numDifferentIntegers2(String word) {
        char str[] = word.toCharArray();
        StringBuilder sb = new StringBuilder();
        Set<String> set = new HashSet<>();
        for (int i = 0; i < str.length; i++) {
            if (Character.isLowerCase(str[i])) {
                str[i] = ' ';
                if (sb.length() > 0) {
                    set.add(sb.toString());
                    sb = new StringBuilder();
                }
            } else if (str[i] == '0') {
                if ((i == 0 || (i > 0 && str[i-1] == ' ')) &&
                        (i < str.length - 1 && Character.isDigit(str[i + 1]))) {
                    str[i] = ' ';
                    if (sb.length() > 0) {
                        set.add(sb.toString());
                        sb = new StringBuilder();
                    }
                } else {
                    sb.append(str[i]);
                }
            } else {
                sb.append(str[i]);
            }
        }
        if (sb.length() > 0) set.add(sb.toString());
        return set.size();
    }


}
