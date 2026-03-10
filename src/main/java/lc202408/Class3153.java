package lc202408;

import java.util.*;

public class Class3153 {

    public static void main(String[] args) {
        int[] nums = new int[]{10,10,10,10};
        System.out.println(sumDigitDifferences(nums));
    }

    public static long sumDigitDifferences(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int k : nums) set.add(k);
        String s[] = new String[set.size()];
        int i = 0;
        for (int k : set) {
            s[i++] = String.valueOf(k);
        }
        Arrays.sort(s);
        long cnt = 0;
        int len = s[0].length();
        Map<String, Integer> map = new HashMap<>();
        i = 0;
        for (int j = len - 1; j >= 0; j--) {
            String ss = s[i].substring(0, j);
            map.put(ss, 1);
            i++;
            while (i < s.length && s[i].substring(0, j).equals(ss)) {
                map.put(ss, map.getOrDefault(ss, 0) + 1);
                i++;
            }
            cnt += (len - ss.length()) * map.get(ss);
        }
        return cnt == 1 ? 0 : cnt;
    }

}
