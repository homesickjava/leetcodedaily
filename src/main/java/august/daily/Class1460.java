package august.daily;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Class1460 {

    public static void main(String[] args) {
        int target[] = new int[]{1,2,3,4};
        int arr[] = new int[]{2,4,1,3};
        System.out.println(canBeEqual(target, arr));
    }

    public static boolean canBeEqual(int[] target, int[] arr) {
        int N = target.length;
        if (target == null && arr == null) {
            return true;
        } else if (target == null) {
            return false;
        } else if (arr == null){
            return false;
        }
        if (N != arr.length) {
            return false;
        }
        Arrays.sort(target);
        Arrays.sort(arr);
        return Arrays.equals(target, arr);
    }

    public static boolean canBeEqual2(int[] target, int[] arr) {
        int N = target.length;
        if (target == null && arr == null) {
            return true;
        } else if (target == null) {
            return false;
        } else if (arr == null){
            return false;
        }
        if (N != arr.length) {
            return false;
        }
        Set<Integer> set = new HashSet<>();
        for (int n : target)
            set.add(n);
        for (int k : arr) {
            if (!set.contains(k)) {
                return false;
            }
        }
        for (int i = 0; i < N; i++) {
            if (target[i] != arr[i]) {
                for (int j = 0; j < arr.length; j++) {
                    if (i != j && target[i] == arr[j]) {
                        arr = reverseArr(arr, i, j);
                    }
                }
            }
        }
        for (int i = 0; i < N; i++) {
            if (target[i] != arr[i]) {
                return false;
            }
        }
        return true;
    }

    // 2,4,1,3   -->  1,4,2,3
    public static int[] reverseArr(int[] arr, int k, int m) {
        int n = arr.length;
        int ans[] = new int[n];
        int L = k;
        int R = m;
        for (int i = 0; i < n; i++) {
            if (i >= k && i <= m) {
                while (k <= R && m >= L) {
                    ans[m--] = arr[k++];
                }
                i = k - 1;
            } else {
                ans[i] = arr[i];
            }
        }
        return ans;
    }




}
