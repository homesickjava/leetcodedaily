package sep;

import java.util.Arrays;

public class Race9182 {

    public static void main(String[] args) {
        System.out.println(longestContinuousSubstring("abcdefghijklmnopqrstuvwxyz"));
    }

    public static int longestContinuousSubstring(String s) {
        char arr[] = s.toCharArray();
        int n = arr.length;
        int max[] = new int[n];
        Arrays.fill(max, 1);
        int ans = 0;
        for (int i = 0; i < n; i++) {
            char c = arr[i];
            for (int j = i + 1; j < n; j++) {
                if (arr[j] == (char)(arr[i] + (j - i))) {
                    max[i]++;
                } else {
                    break;
                }
            }
            ans = Math.max(ans, max[i]);
        }
        return ans;
    }

    public static int process(char[] arr, int l, int r) {
        if (l == r) {
            return 1;
        }
        if (l + 1 == r) {
            return arr[l] + 1 == arr[r] ? 2 : 0;
        }
        int mid = (l + r) >> 1;
        int lenl = 0;
        int lenr = 0;
        lenl = process(arr, l, mid);
        lenr = process(arr, mid + 1, r);
        return Math.max(l, r);
    }

}
