package august.daily;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Class658 {

    public static void main(String[] args) {
        int[] arr = new int[]{1,2,5,5,6,6,7,7,8,9};
        List<Integer> ans = findClosestElements(arr, 7, 7);
        for (int k : ans)
            System.out.println(k);
    }


    public static List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new ArrayList<>();
        for (int i : arr)
            ans.add(i);
        ans.sort((a, b) -> {
            if (Math.abs(a - x) != Math.abs(b - x)) {
                return Math.abs(a - x) - Math.abs(b - x);
            } else {
                return a - b;
            }
        });
        List<Integer> list = ans.subList(0, k);
        Collections.sort(list);
        return list;
    }

    public static List<Integer> findClosestElements2(int[] arr, int k, int x) {
        List<Integer> list = new ArrayList<>();
        int C = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                C = i;
                break;
            } else {
                if (min == Math.abs(x - arr[i])) {
                    C = i;
                }
                min = Math.min(min, Math.abs(x - arr[i]));
            }
        }
        int L = 0;
        int R = 0;
        if (k % 2 == 0) {
            L = Math.max(C - k / 2, 0);
            R = Math.min(L + k - 1, arr.length- 1 );
        } else {
            L = Math.max(C - (k - 1) / 2, 0);
            R = Math.min(L + k - 1, arr.length - 1);
        }
        if (R - L + 1 < k) {
            if (L > 0) {
                L--;
            }
            if (R < arr.length - 1) {
                R++;
            }
        }
        while (R - L + 1 < k  && L >= 0 && R < arr.length) {
            if (Math.abs(arr[L-1] - arr[C]) <= Math.abs(arr[R+1] - arr[C])) {
                if (L > 0) {
                    L--;
                }
            } else {
                if (R < arr.length - 1) {
                    R++;
                }
            }
        }
        for (int i = L; i <= R; i++) {
            list.add(arr[i]);
        }
        return list;
    }



}
