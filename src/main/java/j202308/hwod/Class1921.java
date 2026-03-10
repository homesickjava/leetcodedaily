package j202308.hwod;

import java.util.Arrays;

public class Class1921 {

    public static void main(String[] args) {
        int[] dist = new int[]{1,3,4};
        int[] speed = new int[]{1,1,1};
        System.out.println(eliminateMaximum(dist, speed));
    }




    public static int eliminateMaximum(int[] dist, int[] speed) {
        int n = dist.length;
        Integer id[] = new Integer[n];
        for (int i = 0; i < n; i++) {
            id[i] = i;
        }
        Arrays.sort(id, (a, b) -> (dist[a] - speed[a]) - (dist[b] - speed[b]));
        int ans = 0;
        for (int i = 0; i < n && ans < n; i++, ans++) {
            dist[id[i]] -= speed[id[i]];
            ans++;
            if (dist[id[i]] == 0) {
                break;
            }
        }
        return ans;
    }




}
