package jisuanzhihun;

import java.util.*;

public class DW0316 {

    public static void main(String[] args) {
//        int[] nums = new int[]{1,2,3};
//        System.out.println(sumOfEncryptedInt(nums));
//        int []nums = {1,4,2,3};
//        int queries[][] = {{0,1}};
//        long kk[] = unmarkedSumArray(nums, queries);
//        for (long m : kk)
//            System.out.println(m);


        System.out.println(minimizeStringValue("fd????c?mkhfk?to?l??fgzkkup???qtia"));

//        int []nums = new int[]{2,3,3}; int k = 5;
//        System.out.println(sumOfPower(nums, k));
    }

    public static int sumOfPower(int[] nums, int k) {
        int ans = 0;
        final int MOD = (int) 1e9 + 7;
        int N = nums.length;
        List<int[]> list = new ArrayList<>();

        ans += list.size() % MOD;
        for (int j = 0; j < list.size(); j++) {
            for (int m = 0; m < list.size(); m++) {
                if (j != m) {
                    int x = list.get(j)[0], y = list.get(j)[1];
                    int t = list.get(m)[0], q = list.get(m)[1];
                    int M = y - x + 1, T = q - t + 1;
                    if (y - x == N - 1) M = 1;
                    if (q - t == N - 1) T = 1;
                    ans += M * T % MOD;
                }
            }
        }
        return ans;
    }

    public static String minimizeStringValue(String s) {
        int N = s.length();
        int []cnt = new int[26];
        int special = 0;
        for (int i = 0; i < N; i++) {
            if (s.charAt(i) != '?') {
                cnt[s.charAt(i) - 'a']++;
            } else {
                special++;
            }
        }
        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(26, (a, b) ->
               a.getValue().compareTo(b.getValue()) == 0 ? a.getKey().compareTo(b.getKey()) : a.getValue().compareTo(b.getValue()));
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < 26; i++) {
            map.put((char)('a' + i), cnt[i]);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.add(entry);
        }
        List<Character> list = new ArrayList<>();
        while (special > 0) {
            Map.Entry<Character, Integer> cur = pq.poll();
            list.add(cur.getKey());
            cur.setValue(cur.getValue() + 1);
            pq.add(cur);
            special--;
        }
        list.sort(Comparator.naturalOrder());
        int idx = 0;
        char[] arr = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '?') {
                arr[i] = list.get(idx);
                idx++;
            }
        }
        return new String(arr);
    }


    public static long[] unmarkedSumArray(int[] nums, int[][] queries) {
        int n = nums.length, m = queries.length;
        long ans[] = new long[m];
        Integer id[] = new Integer[n];
        long sum = 0l;
        for (int i = 0; i < n; i++) {
            id[i] = i;
            sum += nums[i];
        }
        Set<Integer> set = new HashSet<>();
        Arrays.sort(id, (a, b) -> nums[a] - nums[b]);
        int j = 0;
        for (int i = 0; i < m; i++) {
            int cur[] = queries[i];
            if (!set.contains(cur[0])) {
                set.add(cur[0]);
                sum -= nums[cur[0]];
            }
            int k = cur[1];
            while (k > 0 && j < n) {
                if (!set.contains(id[j])) {
                    set.add(id[j]);
                    sum -= nums[id[j]];
                    k--;
                }
                j++;
            }
            ans[i] = sum;
        }
        return ans;
    }

    public static int sumOfEncryptedInt(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            char[] arr = String.valueOf(nums[i]).toCharArray();
            int m = arr.length, max = 0;
            for (char c : arr) {
                max = Math.max(max, c - '0');
            }
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < m; j++) {
                sb.append(max);
            }
            ans += Integer.parseInt(sb.toString());
        }
        return ans;
    }

}
