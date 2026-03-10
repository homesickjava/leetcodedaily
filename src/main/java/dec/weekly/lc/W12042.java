package dec.weekly.lc;

import java.util.Arrays;

public class W12042 {

    public static void main(String[] args) {
        int[] skill = new int[]{1,1,2,3};
        System.out.println(dividePlayers(skill));

    }

    public static long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        int n = skill.length;
        long arr[][] = new long[n/2][2];
        for (int i = 0; i < n; i+=2) {
            arr[i/2][0] = skill[i];
            arr[i/2][1] = skill[n - 1 - i];
        }
        long ans = arr[0][0] * arr[0][1];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i][0] + arr[i][1] != arr[i - 1][0] + arr[i - 1][1]) return -1;
            ans += arr[i][0] * arr[i][1];
        }
        return ans;
    }


}
