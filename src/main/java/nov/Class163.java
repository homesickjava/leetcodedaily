package nov;

import java.util.ArrayList;
import java.util.List;

public class Class163 {

    public static void main(String[] args) {
        int []nums = new int[]{};
        List<String> ans = findMissingRanges(nums, 1, 1);
        for (String s: ans)
            System.out.println(s);
    }

    public static List<String> findMissingRanges(int[] nums, int lower, int upper) {
        List<String> res = new ArrayList<>();
        if (nums == null) {
            return null;
        }
        if (nums.length == 0) {
            if (lower == upper) {
                res.add(String.valueOf(upper));
            } else {
                res.add(String.valueOf(lower) + "->" + String.valueOf(upper));
            }
            return res;
        }
        int start = lower, end = nums[0];
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == lower) {
                lower++;
                if (lower > upper) {
                    return res;
                }
                continue;
            } else {
                start = lower;
                end = nums[j] - 1;
                if (end == start) {
                    res.add(String.valueOf(start));
                } else {
                    res.add(String.valueOf(start) + "->" + String.valueOf(end));
                }
                lower = nums[j] + 1;
            }
        }
        start = nums[nums.length - 1] + 1;
        end = upper;
        if (start <= end) {
            if (end == start) {
                res.add(String.valueOf(start));
            } else {
                res.add(String.valueOf(start) + "->" + String.valueOf(end));
            }
        }
        return res;
    }

}
