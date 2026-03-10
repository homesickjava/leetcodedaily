package lc202404;

import java.util.*;

public class Class1766 {

    public static void main(String[] args) {

        int nums[] = {9,16,30,23,33,35,9,47,39,46,16,38,5,49,21,44,17,1,6,37,49,15,23,46,38,9,27,3,24,1,14,17,12,23,43,38,12,4,8,17,11,18,26,22,49,14,9},
                edges[][] = {{17,0},{30,17},{41,30},{10,30},{13,10},{7,13},{6,7},{45,10},{2,10},{14,2},{40,14},{28,40},{29,40},{8,29},{15,29},{26,15},{23,40},{19,23},{34,19},{18,23},{42,18},{5,42},{32,5},{16,32},{35,14},{25,35},{43,25},{3,43},{36,25},{38,36},{27,38},{24,36},{31,24},{11,31},{39,24},{12,39},{20,12},{22,12},{21,39},{1,21},{33,1},{37,1},{44,37},{9,44},{46,2},{4,46}};
        int ans[] = getCoprimes(nums, edges);
        for (int k : ans)
            System.out.println(k);
    }

    static int[] ans = null;
    static List[] gcd = null;
    public static int[] getCoprimes(int[] nums, int[][] edges) {
        int n = nums.length;
        ans = new int[n];
        boolean[] visited = new boolean[n];
        List[] p = new List[n];
        for (int i = 0; i < n; i++) {
            p[i] = new ArrayList();
        }
        for (int[] e : edges) {
            p[e[0]].add(e[1]);
            p[e[1]].add(e[0]);
        }
        gcd = new List[51];
        for (int i = 0; i < 51; i++) {
            gcd[i] = new ArrayList();
        }
        for (int i = 0; i <= 50; i++) {
            for (int j = 0; j <= 50; j++) {
                if (gcd(i, j) == 1) {
                    gcd[i].add(j);
                }
            }
        }
        dfs(nums, p, 0, -1, new ArrayList<>(), visited);
        return ans;
    }

    public static void dfs(int nums[], List[]p, int i, int h, List<Integer> parents, boolean[] visited) {
        boolean f = false;
        for (int j = parents.size() - 1; j >= 0 ; j--) {
            int k = parents.get(j);
            if (gcd[nums[i]].contains(nums[k])) {
                ans[i] = k;
                f = true;
                break;
            }
        }
        ans[i] = !f ? -1 : ans[i];
        visited[i] = true;
        List<Integer> list = p[i];
        for (int c : list) {
            if (c != h && !visited[c]) {
                parents.add(i);
                dfs(nums, p, c, i, parents, visited);
                parents.remove(parents.size() - 1);
            }
        }
    }

    public static int gcd(int m, int n) {
        return n == 0 ? m : gcd(n, m % n);
    }

}
