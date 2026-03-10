package j202308.hwod;

import java.util.ArrayList;
import java.util.List;

public class W0917 {

    public static void main(String[] args) {
        //8,7,3,5,7,2,4,9
        List<Integer> list = new ArrayList<>();
        list.add(8);list.add(7);list.add(3);list.add(5);list.add(7);list.add(2);list.add(4);list.add(9);
        System.out.println(maximumSum(list));
    }

    public static long maximumSum(List<Integer> nums) {
        int n = nums.size();
        long max = 0l, sum = 0l;
        for (int i = 1; i * i < n; i++) {
            int m = i * i;
            for (int j = 1; j <= m; j++) {
                int t = m / j;
                if (t >= 1 && t <= m) {
                    sum += nums.get(t);
                }
            }
            max = Math.max(max, sum);
            sum = 0l;
        }
        return max;
    }

    public static int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int ans = 0;
        for (int i = 0; i < nums.size(); i++) {
            String s = Integer.toBinaryString(i);
            int count = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == '1')
                    count++;
            }
            if (count == k)
                ans += nums.get(i);
        }
        return ans;
    }


}
