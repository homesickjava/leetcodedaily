package jisuanzhihun;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Class228 {

    public static void main(String[] args) {
        int []nums = new int[]{0,2,3,4,6,8,9};
        List<String> list = summaryRanges(nums);
        for (String s : list)
            System.out.println(s);
    }

    public static List<String> summaryRanges(int[] nums) {
        int N = nums.length;
        List<String> list = new ArrayList<>();
        List<Integer> numlist = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= N; i++) {
            if (i != N && nums[i] == nums[i - 1] + 1) {
                numlist.add(nums[i - 1]);
            } else {
                numlist.add(nums[i - 1]);
                Collections.sort(numlist);
                if (numlist.size() > 1)
                    sb.append(numlist.get(0)).append("->").append(numlist.get(numlist.size() - 1));
                else
                    sb.append(numlist.get(0).toString());
                list.add(sb.toString());
                sb.delete(0, sb.length());
                numlist.clear();
            }
        }
        return list;
    }
}
