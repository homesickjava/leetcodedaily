package lc202404;

import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

public class W0414 {

    public static void main(String[] args) {
//        System.out.println(findLatestTime("?0:40"));
        int coins[] = {4,8}, k = 55789;
        System.out.println(findKthSmallest(coins, k));
//        int nums[] = {1,4,3,3,2}, andValues[] = {0,3,3,2};
//        System.out.println(minimumValueSum(nums, andValues));
    }

//    public static int minimumValueSum(int[] nums, int[] andValues) {
//        int n = nums.length, m = andValues.length;
//        int sum = 0, j = 0;
//        outer:
//        for (int i = m - 1; i >= 0; i--) {
//            int k = andValues[i];
//            for (int l = n - 1; l >= 0 ; l--) {
//                if (nums[l] == k) {
//
//                }
//            }
//        }
//    }

    public static long findKthSmallest(int[] coins, int k) {
        int n = coins.length;
        Arrays.sort(coins);
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int max = coins[0] * k;
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (coins[j] % coins[i] != 0) {
                    set.add(coins[i]);
                    set.add(coins[j]);
                }
            }
        }
        if (set.size() == 1 || set.size() == 0) {
            return coins[0] * k;
        }
        for (int t : set) {
            int times = 1;
            while (t * times <= max) {
                if (!pq.contains(t * times))
                    pq.add(t * times);
                times++;
            }
        }
        int t = 1;
        while (t < k && !pq.isEmpty()) {
            t++;
        }
        return pq.peek();
    }

    public static int maximumPrimeDifference(int[] nums) {
        int l = -1, r = -1;
        for (int i = 0; i < nums.length; i++) {
            if (isPrime(nums[i])) {
                l = i;
                break;
            }
        }
        for (int i = nums.length - 1; i >= 0 ; i--) {
            if (isPrime(nums[i])) {
                r = i;
                break;
            }
        }
        return r - l;
    }

    public static boolean isPrime(int v) {
        if (v == 1) return false;
        for (int i = 2; i * i <= v; i++) {
            if (v % i == 0)
                return false;
        }
        return true;
    }


    public static String findLatestTime(String s) {
        if (s.indexOf("?") < 0) return s;
        char arr[] = new char[s.length()];
        arr[2] = ':';
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '?') {
                if (i == 0) {
                    if (s.charAt(i + 1) == '?' || s.charAt(i +1) == '1' || s.charAt(i + 1) == '0') {
                        arr[i] = '1';
                        if (s.charAt(i + 1) == '?') {
                            arr[i + 1] = '1';
                            i = 2;
                        }
                    } else {
                        arr[i] = '0';
                    }
                } else if (i == 1){
                    int k = Integer.parseInt(String.valueOf(s.charAt(i - 1)));
                    if (k >= 1) arr[i] = '1';
                    else arr[i] = '9';
                } else if (i == 3) {
                    arr[i] = '5';
                } else if (i == 4) {
                    arr[i] = '9';
                }
            } else {
                arr[i] = s.charAt(i);
            }
        }
        return String.valueOf(arr);
    }




}
