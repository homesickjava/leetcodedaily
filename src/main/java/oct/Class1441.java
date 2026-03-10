package oct;

import java.util.ArrayList;
import java.util.List;

public class Class1441 {

    public static void main(String[] args) {
        int []target = new int[]{1,2};
        List<String> ans = buildArray(target, 4);
        for (String s : ans)
            System.out.println(s);
    }


    public static List<String> buildArray(int[] target, int n) {
        List<String> ans = new ArrayList<>();
        int idx = 0;
        for (int i = 1; i <= n && idx < target.length; i++) {
            int m = target[idx++];
            if (i < m) {
                int k = i;
                while (k < m) {
                    ans.add("Push");
                    k++;
                }
                k--;
                for (; k >= i; k--) {
                    ans.add("Pop");
                }
                i = m;
            }
            ans.add("Push");
        }
        return ans;
    }

}
