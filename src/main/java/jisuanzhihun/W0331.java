package jisuanzhihun;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class W0331 {

    public static void main(String[] args) {
//        System.out.println(sumOfTheDigitsOfHarshadNumber(23));
        System.out.println(maxBottlesDrunk(13,6));
//        System.out.println(countAlternatingSubarrays(new int[]{0,1,1,1}));
    }

    public static long countAlternatingSubarrays(int[] nums) {
        long res = 0l;
        int N = nums.length;
        int i = 0, j = 0;
        List<Integer> list = new ArrayList<>();
        for (int k = 1; k < N; k++) {
            if (nums[k] == nums[k - 1])
                list.add(k - 1);
        }
        for (int k = 0; k < list.size(); k++) {
            i = j == 0 ? i : list.get(k - 1);
            j = list.get(k);
            if (j > i + 1) {
                int len = j - i + 1;
                while (len > 0) {
                    res += len;
                    len--;
                }
            }
        }
        if (j < N - 1) {
            i = j + 1;
            j = N - 1;
            int len = j - i + 1;
            while (len > 0) {
                res += len;
                len--;
            }
        }
        return res;
    }

    public static int maxBottlesDrunk(int numBottles, int numExchange) {
        int res = numBottles;
        while (numBottles >= numExchange) {
            res++;
            numBottles -= numExchange;
            numBottles += 1;
            numExchange += 1;
        }
        return res;
    }

    public static int sumOfTheDigitsOfHarshadNumber(int x) {
        int k = 0, t = x;
        while (x > 0) {
            k += x % 10;
            x /= 10;
        }
        if (t % k == 0) {
            return k;
        }
        return -1;
    }

}
