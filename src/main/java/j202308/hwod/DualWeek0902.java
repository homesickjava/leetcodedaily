package j202308.hwod;

import java.util.*;

public class DualWeek0902 {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1); list.add(1); list.add(1); list.add(2); //list.add(1); list.add(7); // list.add(4);
        System.out.println(maxSum(list, 2, 4));
    }

    public static long maxSum(List<Integer> nums, int m, int k) {
        int n = nums.size();
        if (n < k) return 0l;
        long ans = 0l, res = 0l;
        Map<Integer, List<Integer>> map = new HashMap<>();
        Set<Integer> settotal = new HashSet<>();
        settotal.addAll(nums);
        for (int i = 0; i < n; i++) {
            int key = nums.get(i);
            map.putIfAbsent(key, new Stack<>());
            map.get(key).add(i);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i <= 9; i++) {
            List<Integer> list = map.get(i);
            for (int j = 1; j < list.size(); j++) {
                if (list.get(list.size() - j) - list.get(j - 1) < k) {
                    set.add(i);
                    break;
                }
            }
        }
        long sum = 0;
        Set<Integer> diffset = new HashSet<>();
        for (int i = 0; i < i + k; i++) {
            sum += nums.get(i);
            diffset.add(nums.get(i));
        }
        for (int i = 0; i < n; i++) {
            int r = i;
            while (r < i + k) {

            }
            if (!set.contains(nums.get(i))) {

            }
        }
        return ans;
        /*
        for (int i = 0; i <= n - k; i++) {
            int r = i;
            while (r < i + k && r < n) {
                int key = nums.get(r);
                if (!map.containsKey(key)) {
                    map.put(key, new Stack<>());
                    map.get(nums.get(i)).add(i);
                }
                set.add(key);
                res += key;
                r++;
            }
            if (set.size() < m) {
                res = 0;
            }
            ans = Math.max(ans, res);
            res = 0;
            set.clear();
            map.clear();
        }
        return ans;
         */
    }

    public static boolean canBeEqual(String s1, String s2) {
        if (s1.equals(s2)) return true;
        int n = s1.length();
        char arr1[] = s1.toCharArray();
        char arr2[] = s2.toCharArray();
        for (int i = 0; i < n; i++) {
            if (arr1[i] == arr2[i]) continue;
            else {
                if (i + 2 < n) {
                    char tmp = arr1[i];
                    arr1[i] = arr1[i + 2];
                    arr1[i + 2] = tmp;
                } else {
                    return false;
                }
            }
        }
        return String.valueOf(arr1).equals(s2);
    }


    public static boolean checkStrings(String s1, String s2) {
        if (s1.equals(s2)) return true;
        int n = s1.length();
        Map<String, List<Integer>> map1odd = new HashMap<>();
        Map<String, List<Integer>> map2odd = new HashMap<>();
        Map<String, List<Integer>> map1even = new HashMap<>();
        Map<String, List<Integer>> map2even = new HashMap<>();
        for (int i = 0; i < n; i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (i % 2 == 0) {
                map1even.putIfAbsent(c1+"even", new ArrayList<>());
                map1even.get(c1+"even").add(i);
                map2even.putIfAbsent(c2+"even", new ArrayList<>());
                map2even.get(c2+"even").add(i);
            } else {
                map1odd.putIfAbsent(c1+"odd", new ArrayList<>());
                map1odd.get(c1+"odd").add(i);
                map2odd.putIfAbsent(c2+"odd", new ArrayList<>());
                map2odd.get(c2+"odd").add(i);
            }
        }
        for (int i = 0; i < 26; i++) {
            char c = (char)('a' + i);
            List<Integer> charPos1even = map1even.get(c+"even");
            List<Integer> charPos1odd = map1odd.get(c+"odd");
            List<Integer> charPos2even = map2even.get(c+"even");
            List<Integer> charPos2odd = map2odd.get(c+"odd");
            boolean isNullAndNotNull = (charPos1even == null && charPos2even != null) ||
                    (charPos1even != null && charPos2even == null) ||
                    (charPos1odd == null && charPos2odd != null) ||
                    (charPos1odd != null && charPos2odd == null);
            if (isNullAndNotNull) return false;
            boolean isNotNull1 = charPos1even != null && charPos2even != null;
            boolean isNotNull2 = charPos2odd != null && charPos1odd != null;
            boolean isNull1 = charPos1even == null && charPos2even == null;
            boolean isNull2 = charPos2odd == null && charPos1odd == null;
            if (isNotNull1 || isNotNull2) {
                if ((isNotNull1 && charPos2even.size() != charPos1even.size()) ||
                        (isNotNull2 && charPos2odd.size() != charPos1odd.size()))
                    return false;
            } else if (isNull1 || isNull2){
                continue;
            } else {
                return false;
            }
        }
        return true;
    }
}
