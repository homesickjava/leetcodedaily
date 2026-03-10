package jisuanzhihun;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class W0310 {

    public static void main(String[] args) {
//        int []apple = {9,6,2,3,9}, capacity = {3,5,6,6,1,8,4};
//        System.out.println(minimumBoxes(apple, capacity));
//        int []happiness = {12,1,42};
//        int k = 3;
//        System.out.println(maximumHappinessSum(happiness, k));
        String[] arr = {"abc","bcd","abcd"};
        String []ans = shortestSubstrings(arr);
        for (String k : ans)
            System.out.println(k);
    }

    public static String[] shortestSubstrings(String[] arr) {
        int N = arr.length;
        String[] ans = new String[N];
        StringBuilder fullSB = new StringBuilder();
        for (String s : arr) fullSB.append(s).append(".");
        String full = fullSB.toString();
        int idx = 0, L = 0, R = arr[0].length() + 1;
        for (int i = 0; i < N; i++) {
            String cur = arr[i];
            String matchS1 = full.substring(0, L);
            String matchS2 = R < full.length() ? full.substring(R) : "";
            String match = matchS1 + matchS2;
            if (match.indexOf(cur) >= 0) ans[i] = "";
            else {
                int LEN = 2;
                arr[i] = getSub(cur, LEN, match);
                if (i == N - 1 && arr[i] == null) {
                    for (int len = LEN + 1; len <= N + 1; len++) {
                        ans[i] = getSub(cur, len, match);
                        if (ans[i] != null) break;
                    }
                }
            }
            L += cur.length() + 1; R += cur.length() + 1;
        }
        return ans;
    }

    public static String getSub(String cur, int len, String match) {
        String last = null, sub = null;
        for (int j = 0; j + len < cur.length() + 1; j++) {
            sub = cur.substring(j, j + len);
            if (match.indexOf(sub) < 0) {
                sub = last != null && last.compareTo(sub) < 0 ? last : sub;
                return sub;
            }
            last = sub;
        }
        return null;
    }

    /**
     * T2
     * @param happiness
     * @param k
     * @return
     */
    public static long maximumHappinessSum(int[] happiness, int k) {
        long happy = 0l;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int n : happiness) pq.add(n);
        int unhappy = 0;
        while (!pq.isEmpty() && k > 0) {
            happy += Math.max(pq.poll() - unhappy, 0);
            k--;
            unhappy++;
        }
        return happy;
    }


    /**
     * T1
     * @param apple
     * @param capacity
     * @return
     */
    public static int minimumBoxes(int[] apple, int[] capacity) {
        int ans = 0;
        PriorityQueue<Integer> pqbox = new PriorityQueue<>((a, b) -> b - a);
        PriorityQueue<Integer> pqapp = new PriorityQueue<>((a, b) -> b - a);
        for (int m : apple) pqapp.add(m);
        for (int n : capacity) pqbox.add(n);
        int restapp = 0, restbox = 0;
        while (!pqapp.isEmpty() || (pqapp.isEmpty() && restapp > 0)) {
            int myapple = restapp;
            if (!pqapp.isEmpty()) myapple += pqapp.poll();
            if (!pqbox.isEmpty()) {
                if (restbox < myapple) {
                    ans++;
                    int box = pqbox.poll() + restbox;
                    if (myapple == box) {
                        restapp = 0; restbox = 0;
                        continue;
                    }
                    else if (myapple > box) {
                        restapp = myapple - box;
                        restbox = 0;
                    } else {
                        restbox = box - myapple;
                        restapp = 0;
                    }
                } else {
                    restbox = restbox - myapple;
                }
            }
        }
        return ans;
    }

}
