package july.daily;

import java.util.*;

public class Class1331 extends HashMap<Integer, Integer> {

    public static void main(String[] args) {
        int[] arr = new int[]{40,10,20,30};
        int ans[] = arrayRankTransform(arr);
        for (int i:ans)
            System.out.println(i);
    }

    public static int[] arrayRankTransform(int[] arr) {
        Set<Integer> set = new TreeSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        Map<Integer, Integer> map = new HashMap<>();
        int i = 1;
        for (int k : set)
            map.put(k, i++);
        int ans[] = new int[arr.length];
        int idx = 0;
        for (int k : arr){
            ans[idx++] = map.get(k);
        }
        return ans;
    }

}
