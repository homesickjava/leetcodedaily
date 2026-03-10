package lc202408;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Class3144 {

    public static void main(String[] args) {
        String[] arr = new String[5];
        arr[0] = "aca";
        arr[1] = "bbc";
        arr[2] = "acd";
        arr[3] = "cet";
        arr[4] = "wrw";
        String[] ans = sort(arr);
        for (String s : ans)
            System.out.println(s);
    }

    public static String[] sort(String[] arr) {
        int N = arr.length;
        Integer id[] = new Integer[N];
        for (int i = 0; i < N; i++) {
            id[i] = i;
        }
        for (int i = 0; i < N; i++) {
            String m = arr[i];
            for (int j = N - 1; j >= 0; j--) {
                String n = arr[j];
                if (i < j && m.compareTo(n) > 0) {
                    int k = id[i];
                    id[i] = id[j];
                    id[j] = k;
                }
            }
        }
        for (int i = 0; i < N; i++) {
            System.out.println(arr[id[i]]);
        }
        return arr;
    }

    public static int minimumSubstringsInPartition(String s) {
        int N = s.length();
        if (N == 1) return 1;
        process(N - 1, 0, s);
        return count;
    }
    static int MAX = Integer.MIN_VALUE;
    static int count = Integer.MAX_VALUE;
    static Map<String, Integer> map = new HashMap<>();
    public static void process(int i, int cnt, String s) {
        if (i == 0) return;

    }

}
