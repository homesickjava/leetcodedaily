package oct;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Class769 {

    public static void main(String[] args) {
        int arr[] = new int[]{1,0,2,3,4};
        System.out.println(maxChunksToSorted(arr));
    }

    public static int maxChunksToSorted(int[] arr) {
        int n = arr.length;
        int[] orarr = Arrays.copyOf(arr, n);
        Arrays.sort(orarr);
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(orarr[i], i);
        }
        int ans = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            ans++;
            int j = i;
            max = map.get(arr[i]);
            while (j <= max) {
                max = Math.max(max, map.get(arr[j]));
                j++;
            }
            i = Math.max(i, max);
        }
        return ans;
    }



}
