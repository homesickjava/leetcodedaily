package lc2026.lc202603;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Class190 {

    public static void main(String[] args) {
        String nums[] = new String[]{"01","10"};
        System.out.println(findDifferentBinaryString(nums));
    }

    public static String findDifferentBinaryString(String[] nums) {
        int N = nums.length;
        char c[] = new char[N];
        for (int i = 0; i < N; i++) {
            c[i] = nums[i].charAt(i) == '0' ? '1' : '0';
        }
        return String.valueOf(c);
    }
}
