package july.daily;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Class315 {

    public static void main(String[] args) {
        int nums[] = new int[]{5,2,6,1};
        List<Integer> ans = countSmaller(nums);
        for (int i : ans)
            System.out.println(i);
    }

    public static List<Integer> countSmaller(int[] nums) {
        List<Integer> count = new ArrayList<>();
        return null;
    }

    public void process(int[] nums, int l, int r) {
        int mid = (l + r) >> 1;

    }

    //错误的代码
    public static List<Integer> countSmaller2(int[] nums) {
        int N = nums.length - 1;
        List<Integer> count = new ArrayList<>();
        count.add(0);
        if (nums[N - 1] < nums[N]) {
            count.add(1);
        } else {
            count.add(0);
        }
        int c = count.get(count.size() - 1);
        for (int i = nums.length - 2; i > 0; i--) {
            if (nums[i - 1] < nums[i]) {
                count.add(++c);
            } else {
                count.add(c);
            }
        }
        Collections.reverse(count);
        return count;
    }

}
