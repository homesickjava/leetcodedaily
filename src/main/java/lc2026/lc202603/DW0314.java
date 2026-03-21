package lc2026.lc202603;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DW0314 {

    public static void main(String[] args) {

        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        String text = "Hello World, this is an API Gateway example.";
        Map<Character, Long> collect = text.toLowerCase()
                .chars()
                .mapToObj(c -> (char) c)
                .filter(c -> vowels.contains(c))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));
        for (char c : collect.keySet()) {
            System.out.println(c + " " + collect.get(c));
        }

//        System.out.println(countFancy(1284, 213728550));
    }

    public static long countFancy3(long l, long r) {
        boolean arr[] = new boolean[16 * 9]; //144
        Arrays.fill(arr, true);
        for (int i = 1; i < 10; i++) {
            String ss = i + "" + i;
            Integer ii = Integer.parseInt(ss);
            arr[ii] = false;
        }
        int i = 1, j = 0, k = 0;
        while (j <= 4 && k < 10) {
            String ss = i + j + k + "";
            Integer ii = Integer.parseInt(ss);
            if (i == j || i == k || j == k) arr[ii] = false;
            if (i < j && j >= k)  arr[ii] = false;
            if (i > j) arr[ii] = false;
        }

        int sumL = 0;
        String strR = String.valueOf(r), str = String.valueOf(l);
        str = "0".repeat(strR.length()-str.length()) + str;
        int id = 0, lastN = 0, ans = 0;
        while (id < str.length()) {
            sumL += str.charAt(id) - '0';
            if (id == str.length() - 1) lastN = str.charAt(id) - '0';
            id++;
        }
        int len = strR.length(), limit = 9, pos = strR.length() - 1, sum = sumL;
        long sumVertical = 0, sumHorizontal = 0;
        while (pos >= 0) {
            int bit = lastN;
            while (bit <= 9) {
                if (arr[sum]) ans++;
                bit++;
                sum++;
            }


            pos--;
            int cur = str.charAt(pos) - '0' + 1;
            sum = sumL;
            sum -= lastN;
            sum++;
            lastN = 0;
            sumL = sum;
        }
        return ans;
    }

    public static long countFancy(long l, long r) {
        long ans = 0;
        //digitDP : pos，当前值，上一个值，状态，sum求和
        //状态：0, 上升; 1，下降; 2，不确定
        for (long i = l; i <= r; i++) {
            String str = String.valueOf(i);
            if (str.length() == 1) {
                ans++;
                continue;
            }
            int pos = 1;
            int cur = str.charAt(pos) - '0';
            int pre = str.charAt(pos - 1) - '0';
            int sum = cur + pre, status = pre == cur ? 2 : pre < cur ? 0 : 1;
            ans += dp(pos, cur, pre, status, sum, str);
        }
        return ans;
    }

    public static long dp(int pos, int cur, int pre, int status, int sum, String str) {
        int len = str.length();
        if (pos == len - 1) {
            if (status == 2) {
                String sumStr = String.valueOf(sum);
                if (sumStr.length() == 1) return 1;
                int k = 1;
                while (k < sumStr.length() && sumStr.charAt(k) < sumStr.charAt(k - 1)) k++;
                if (k == sumStr.length()) return 1;
                k = 1;
                while (k < sumStr.length() && sumStr.charAt(k) > sumStr.charAt(k - 1)) k++;
                if (k == sumStr.length()) return 1;
                return 0;
            } else {
                return 1;
            }
        }
        int next = str.charAt(pos + 1) - '0';
        if (status == 0 && cur < next)
            return dp(pos + 1, next, cur, status, sum + next, str);
        if (status == 1 && cur > next)
            return dp(pos + 1, next, cur, status, sum + next, str);
        int k = pos + 1;
        while (k < len) {
            sum += str.charAt(k++) - '0';
        }
        String sumStr = String.valueOf(sum);
        return dp(sumStr.length() - 1, cur, pre, 2, sum, sumStr);
    }


    public static long countFancyOutOfTimeLimit(long l, long r) {
        long ans = 0;
        for (long i = l; i <= r; i++) {
            String str = String.valueOf(i);
            int len = str.length();
            if (len == 1) {
                ans++;
            }
            else if (asc(str) || desc(str)) {
                ans++;
            } else {
                int sum = 0;
                for (int j = 0; j < len; j++) {
                    sum += Integer.parseInt(str.substring(j, j + 1));
                }
                if (asc(String.valueOf(sum)) || desc(String.valueOf(sum))) {
                    ans++;
                }
            }
        }
        return ans;
    }

    public static boolean desc(String str) {
        int k = 0, len = str.length();
        while (k + 1 < len && str.charAt(k) > str.charAt(k + 1)) k++;
        if (k == len - 1) {
            return true;
        } else {

        }
        return false;
    }

    public static boolean asc(String str) {
        int k = 0, len = str.length();
        while (k + 1 < len && str.charAt(k) < str.charAt(k + 1)) k++;
        if (k == len - 1) {
            return true;
        }
        return false;
    }

    public static int minCost(int[] nums1, int[] nums2) {
        int N = nums1.length;
        int max1 = 0, max2 = 0;
        for (int i = 0; i < N; i++) {
            max1 = Math.max(max1, nums1[i]);
            max2 = Math.max(max2, nums2[i]);
        }
        int arr1[] = new int[max1 + 1];
        int arr2[] = new int[max2 + 1];
        for (int i = 0; i < N; i++) {
            arr1[nums1[i]]++;
            arr2[nums2[i]]++;
        }
        int res = 0, max = Math.max(max1, max2), min = Math.min(max1, max2);
        int arr[] = max2 > max1 ? arr2 : arr1;
        for (int j = 0; j <= max; j++) {
            if (j <= min) {
                if (Math.abs(arr1[j] - arr2[j]) % 2 != 0) return -1;
                res += Math.abs(arr1[j] - arr2[j]) / 2;
            } else {
                if (arr[j] % 2 != 0) return -1;
                res += arr[j] / 2;
            }
        }
        return res/2;
    }





    public static long gcdSum(int[] nums) {
        int max = 0, N = nums.length;
        int prefixGcd[] = new int[N];
        for (int i = 0; i < N; i++) {
            max = Math.max(max, nums[i]);
            prefixGcd[i] = gcd(max,nums[i]);
        }
        Arrays.sort(prefixGcd);
        long res = 0;
        int left = 0, right = N - 1;
        while (left < right) {
            if (left == right) return res;
            res += gcd(prefixGcd[right--], prefixGcd[left++]);
        }
        return res;
    }

    public static int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }








    public static int firstUniqueEven(int[] nums) {
        int N = nums.length, max = Integer.MIN_VALUE;
        for (int k : nums) max = Math.max(max, k);
        int[] arr = new int[max + 1];
        for (int i = N - 1; i >= 0; i--) {
            if (nums[i] % 2 == 0) {
                arr[nums[i]]++;
            }
        }
        for (int i = 0; i < N; i++) {
            if (nums[i] % 2 == 0 && arr[nums[i]] == 1) {
                return  nums[i];
            }
        }
        return -1;
    }






}
