package dec.zuoshen.c202211MonW4;

import java.util.HashMap;
import java.util.Map;

/**
 * 来自国外题目论坛
 * 给定一个非负数组arr
 * 如何两个数差值的绝对值，如果arr中没有，都要加入到arr里
 * 然后新的arr继续，任何两个数差值的绝对值，如果arr中没有，
 * 都要加入到arr里
 * 一直到arr大小固定
 * 请问最终arr长度是多少
 * 1 <= arr的长度 <= 10^5
 * 0 <= arr的数值 <= 10^5
 */
public class C202211MonW4_1 {

    public static int getLength(int[] arr) {
        //1，求数组中最大的数
        //2，求所有数的最大公约数
        //3，把有重复的数字存到map里
        int gcd = 0;
        int max = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : arr) {
            map.put(n, map.getOrDefault(n, 0) + 1);
            max = Math.max(max, n);
            if (n != 0) gcd = n;
        }
        //如果数组中都是0，返回数组的长度
        if (gcd == 0) return arr.length;
        //求所有数的gcd
        for (int n : arr) {
            if (n != 0)
                gcd = gcd(gcd, n);
        }
        int ans = max / gcd; // 没有0，也没有重复值
        ans += map.getOrDefault(0, 0);  // 加上0
        //加上重复的数字
        boolean f = false;
        for (int k : arr) {
            //加上重复的数字
            ans += map.get(k) - 1;
            //如果数字中有重复的数字，但是没有0，需要加上一个0
            if (!f && map.get(k) > 1 && !map.containsKey(0)) {
                ans++;
                f = true;
            }
        }
        return ans;
    }

    public static int gcd(int m, int n) {
        return n == 0 ? m : gcd(n, m % n);
    }

}
