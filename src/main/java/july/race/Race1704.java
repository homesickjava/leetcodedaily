package july.race;

import java.util.*;

public class Race1704 {

    public static void main(String[] args) {
        int nums[] = new int[]{3,2,6,2,35,5,35,2,5,8,7,3,4};
        int div[] = new int[]{105,70,70,175,105,105,105};
        System.out.println(minOperations(nums, div));
    }

    public static List<Integer> f(int n) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 2; i < n/2; i++) {
            while (n % i == 0) {
                ans.add(i);
                System.out.println(i);
                n = n / i;
            }
        }
        if (n > 1)
            System.out.println(n);
        return ans;
    }

    /** 求最大公约数
    public static void main(String[] args) {
        int nums[] = new int[]{3,2,6,2,35,5,35,2,5,8,7,3,4};
        int div[] = new int[]{105,70,70,175,105,105,105};
//        System.out.println(minOperations(nums, div));
        int n = 5, x, y ,temp;
        temp = div[0];
        for (int i = 0; i < div.length - 1; i++) {
            x = temp;
            y = div[i+1];
            temp = gys(x, y);
        }
        System.out.println(temp);
    }

    public static int gys(int a, int b) {
        int temp ;
        while (b!=0) {
            temp = a % b;
            a = b;
            b = temp;
        }
        System.out.println(a);
        return a;
    }
    */

    /** 自己写的，超时*/
    public static int minOperations(int[] nums, int[] numsDivide) {
        if (numsDivide == null || numsDivide.length == 0)
            return -1;
        Arrays.sort(nums);
        Arrays.sort(numsDivide);
        if (nums[0] > numsDivide[0])
            return -1;
        int min = Integer.MAX_VALUE;
        boolean flag = true;
        int old = 0;
        outer:
        for (int i = 0; i < nums.length; i++) {
            if (!flag && nums[i] == old)
                continue outer;
            flag = true;
            for (int j = 0; j < numsDivide.length; j++) {
                if (numsDivide[j] % nums[i] != 0) {
                    flag = false;
                }
            }
            if (flag) {
                min = Math.min(min, nums[i]);
            }
            old = nums[i];
        }
        if (min == Integer.MAX_VALUE)
            return -1;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < min)
                ans++;
        }
        return ans;
    }

    public void process(int[] numsDivide, int i, int n) {
        if (numsDivide[i] % n == 0) {
            process(numsDivide, i++, n);
        }
    }

}
